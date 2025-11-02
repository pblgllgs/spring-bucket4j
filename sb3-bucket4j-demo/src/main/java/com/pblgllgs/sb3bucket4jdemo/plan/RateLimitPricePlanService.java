package com.pblgllgs.sb3bucket4jdemo.plan;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Duration;

/*
 *
 * @author pblgl
 * Created on 25-04-2024
 *
 */
@Service
public class RateLimitPricePlanService {

    @Value("${rate.limit.client.basic}")
    private String basic;

    @Value("${rate.limit.client.free}")
    private String free;

    public Bucket getPlanServiceBucket(String clientToken){
        return Bucket.builder()
                .addLimit(getClientBandwidth(clientToken))
                .build();
    }

    private Bandwidth getClientBandwidth(String clientToken) {
        if (clientToken.equals(basic)){
            return Bandwidth.classic(5, Refill.intervally(5,Duration.ofMinutes(1)));
        }else if (clientToken.equals(free)){
            return Bandwidth.classic(25, Refill.intervally(25,Duration.ofMillis(15000)));
        }
        return Bandwidth.simple(2, Duration.ofMinutes(1));
    }

}
