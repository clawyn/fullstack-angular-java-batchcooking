package com.clawyn.demomeal.bll;

import com.clawyn.demomeal.dl.entities.User;

public  interface AuthService {
    void register(User user);

    User login(String email, String password);
}
