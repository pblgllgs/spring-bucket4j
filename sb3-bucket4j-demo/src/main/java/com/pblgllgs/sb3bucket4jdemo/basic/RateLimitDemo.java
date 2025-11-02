package com.pblgllgs.sb3bucket4jdemo.basic;
/*
 *
 * @author pblgl
 * Created on 25-04-2024
 *
 */

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;

@RestController
@RequestMapping("/rate-limit")
public class RateLimitDemo {

    Refill refill = Refill.intervally(2, Duration.ofMillis(5000));

    private final Bucket bucket = Bucket.builder()
            .addLimit(Bandwidth.classic(2, refill))
            .build();


    @GetMapping("/demo")
    public ResponseEntity<String> demo() {
        if (bucket.tryConsume(1)){
            return new ResponseEntity<>("Consumed Successfully", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Too many request", HttpStatus.TOO_MANY_REQUESTS);
        }
    }
}
