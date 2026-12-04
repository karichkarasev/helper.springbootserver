package com.sandwich.helper.controller;

import com.sandwich.helper.models.users.UserDao;
import com.sandwich.helper.models.users.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserApiController {

    @Autowired
    private UserDao userDao;

    @GetMapping("/users/{email}")
    public UserEntity getUser(@PathVariable String email) {
        return userDao.getUserByEmail(email);
    }

    @GetMapping("/volunteers/available/{id}")
    public boolean isVolunteerAvailable(@PathVariable Long id) {
        return userDao.isVolunteer(id);
    }

    @GetMapping("/volunteers/skills/{id}")
    public List<String> getVolunteerSkills(@PathVariable Long id) {
        return userDao.getVolunteerSkills(id);
    }
}
