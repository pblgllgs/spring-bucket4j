package com.pblgllgs.sb3bucket4jredis.services;
/*
 *
 * @author pblgl
 * Created on 25-04-2024
 *
 */

import java.util.Optional;


import com.pblgllgs.sb3bucket4jredis.exception.UserNotFoundException;
import com.pblgllgs.sb3bucket4jredis.model.User;
import com.pblgllgs.sb3bucket4jredis.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private static final Logger LOG = LoggerFactory.getLogger(UserService.class);

    @Autowired
    UserRepository userRepository;

    @Cacheable(value="userList", key="#user")
    public User getUser(String  user) {
        Optional<User> userOp = userRepository.findById(Integer.parseInt(user));
        if(userOp.isPresent()) {
            return userOp.get();
        } else {
            throw new UserNotFoundException("user not found");
        }
    }

    @CacheEvict(value="userList", allEntries = true)
    @Scheduled(fixedDelayString = "${caching.spring.userListTTL}", initialDelay = 50000)
    public void deleteUserList() {
        LOG.info("Evict User List");
    }
}
