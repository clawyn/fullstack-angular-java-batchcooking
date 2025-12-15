package com.clawyn.demomeal.bll.impls;


import lombok.RequiredArgsConstructor;
import com.clawyn.demomeal.bll.UserService;
import com.clawyn.demomeal.dal.repositories.UserRepository;
import com.clawyn.demomeal.dl.entities.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User save(User user) {
        if (userRepository.existsById(user.getId())) {
            throw new RuntimeException("id already exists");
        }
        userRepository.save(user);
        return user;
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("id not found")
        );
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public void update(Long id, User user) {
        User existingUser = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("id not found")
        );
        existingUser.setName(user.getName());
        existingUser.setPassword(user.getPassword());
        existingUser.setEmail(user.getEmail());
        existingUser.setUserRole(user.getUserRole());
        userRepository.save(existingUser);
    }

    @Override
    public void deleteById(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("id not found");
        }
        userRepository.deleteById(id);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElseThrow();
    }
}
