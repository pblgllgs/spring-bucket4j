package com.pblgllgs.sb3bucket4jdemo.plan;
/*
 *
 * @author pblgl
 * Created on 25-04-2024
 *
 */

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;

@RestController
@RequestMapping("/rate-limit")
public class RateLimitDemo {

    private Bucket bucket;

    @Autowired
    private RateLimitPricePlanService rateLimitPricePlanService;

    @GetMapping("/generate-tokens/{clientToken}")
    public ResponseEntity<String> generate(@PathVariable() String clientToken) {
        bucket = rateLimitPricePlanService.getPlanServiceBucket(clientToken);
        return new ResponseEntity<>("Generated Successfully", HttpStatus.OK);
    }



    @GetMapping("/demo")
    public ResponseEntity<String> demo() {
        if (bucket.tryConsume(1)){
            return new ResponseEntity<>("Consumed Successfully", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Too many request", HttpStatus.TOO_MANY_REQUESTS);
        }
    }
}
