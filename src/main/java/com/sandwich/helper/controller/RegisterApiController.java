package com.sandwich.helper.controller;

import com.sandwich.helper.models.users.UserDao;
import com.sandwich.helper.models.users.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class RegisterApiController {

    @Autowired
    private UserDao userDao;

    @PostMapping("/users/register")
    public ResponseEntity<String> registerNewUser(@RequestParam("first_name") String firstName,
                                                  @RequestParam("second_name") String secondName,
                                                  @RequestParam("username") String username,
                                                  @RequestParam("email") String email,
                                                  @RequestParam("password") String password) {

    if(firstName.isEmpty() || secondName.isEmpty() || username.isEmpty() || email.isEmpty() || password.isEmpty()) {
        return new ResponseEntity<>("Заполните все поля", HttpStatus.BAD_REQUEST);
    }
    password = BCrypt.hashpw(password, BCrypt.gensalt());
    int result = userDao.registerNewUserMethod(firstName, secondName, username, email, password);
    if(result != 1) {
        return new ResponseEntity<>("Произошла ошибка", HttpStatus.BAD_REQUEST);
        }
    return new ResponseEntity<>("Регистрация успешна", HttpStatus.OK);
    }

    @PostMapping("/volunteers/register")
    public ResponseEntity<String> registerNewVolunteer(@RequestParam("is_available") boolean isAvailable,
                                                       @RequestParam("skills") String skills,
                                                       @RequestParam("user_id") Long id,
                                                       @RequestParam("completed_tasks") int completedTasksCount) {
        int result = userDao.registerNewVolunteer(isAvailable, skills, id, completedTasksCount);
        if(result != 1) {
            return new ResponseEntity<>("Произошла ошибка", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>("Вы стали волонтёром!", HttpStatus.OK);
    }

    @GetMapping("/users/get-all")
    public List<UserEntity> getAllUsers() {
        return userDao.getAllUsers();
    }

    @GetMapping("/users/get-firstUser")
    public UserEntity getFirstUser() {
        return userDao.getAllUsers().getFirst();
    }
}
