package com.clawyn.demomeal.bll.impls;

import lombok.RequiredArgsConstructor;
import com.clawyn.demomeal.bll.AuthService;
import com.clawyn.demomeal.dal.repositories.UserRepository;
import com.clawyn.demomeal.dl.entities.User;
import com.clawyn.demomeal.dl.enums.UserRole;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void register(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {

            throw new RuntimeException();
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setUserRole(UserRole.USER);
        userRepository.save(user);
    }

    @Override
    public User login(String email, String password) {
        User user = userRepository.findByEmail(email).orElseThrow(

                () -> new RuntimeException("Utilisateur non trouvé avec l'email : " + email)
        );
        if (!passwordEncoder.matches(password, user.getPassword())) {

            throw new RuntimeException("Mot de passe invalide pour l'utilisateur : " + email);
        }
        return user;
    }
}
