package com.clawyn.demomeal.bll;



import com.clawyn.demomeal.dl.entities.User;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {
    User save (User user);
    User findById(Long id);
    List<User> findAll();
    void update(Long id, User user);
    void deleteById(Long id);
}
