package com.pblgllgs.sb3bucket4jredis.repository;
/*
 *
 * @author pblgl
 * Created on 25-04-2024
 *
 */
import java.util.Optional;

import com.pblgllgs.sb3bucket4jredis.model.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Integer> {

    Optional<User> findById(Integer userId);
}
