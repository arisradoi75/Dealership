package com.exemple.companie.domain.user;

import com.exemple.companie.domain.DDD;
import java.util.Optional;

@DDD.Repository
public interface UserRepository {

    User save(User user);

    Optional<User> findById(Integer id);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
}
