package com.pblgllgs.sb3bucket4jredis.services;
/*
 *
 * @author pblgl
 * Created on 25-04-2024
 *
 */

import com.pblgllgs.sb3bucket4jredis.model.User;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.BucketConfiguration;
import io.github.bucket4j.Refill;
import io.github.bucket4j.distributed.proxy.ProxyManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.function.Supplier;

@Service
public class RateLimiter {

    @Autowired
    UserService userService;

    @Autowired
    ProxyManager<String> proxyManager;

    public Bucket resolveBucket(String key) {
        Supplier<BucketConfiguration> configSupplier = getConfigSupplierForUser(key);

        return proxyManager.builder().build(key, configSupplier);
    }

    private Supplier<BucketConfiguration> getConfigSupplierForUser(String userId) {
        User user = userService.getUser(userId);

        Refill refill = Refill.intervally(user.getLimitRate(), Duration.ofMinutes(1));
        Bandwidth limit = Bandwidth.classic(user.getLimitRate(), refill);
        return () -> (BucketConfiguration.builder().addLimit(limit).build());

    }
}
