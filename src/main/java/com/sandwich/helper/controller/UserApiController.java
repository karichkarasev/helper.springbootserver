package com.sandwich.helper.controller;

import com.sandwich.helper.models.users.UserDao;
import com.sandwich.helper.models.users.UserEntity;
import com.sandwich.helper.models.volunteers.Volunteer;
import com.sandwich.helper.models.volunteers.VolunteerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserApiController {

    @Autowired
    private UserDao userDao;

    @Autowired
    private VolunteerRepository volunteerRepository;

    @GetMapping("/users/{email}")
    public UserEntity getUser(@PathVariable String email) {
        return userDao.getUserByEmail(email);
    }

    @GetMapping("/volunteers/get/{id}")
    public boolean isVolunteer(@PathVariable Long id) {
        if(volunteerRepository.getVolunteer(id) != null) {
            return true;
        };
        return false;
    }

    @GetMapping("/volunteers/available/{id}")
    public boolean isVolunteerAvailable(@PathVariable Long id) {
        return volunteerRepository.checkAvailableById(id);
    }

    @GetMapping("/volunteers/skills/{id}")
    public List<String> getVolunteerSkills(@PathVariable Long id) {
        return userDao.getVolunteerSkills(id);
    }

    @GetMapping("/volunteers/get-completed-tasks-count/{id}")
    public int getCompletedTasksCount(@PathVariable Long id) {
        return volunteerRepository.getCompletedTasksCountById(id);
    }
}
