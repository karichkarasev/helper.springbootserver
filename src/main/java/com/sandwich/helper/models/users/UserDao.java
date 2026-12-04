package com.sandwich.helper.models.users;

import com.sandwich.helper.models.volunteers.Volunteer;
import com.sandwich.helper.models.volunteers.VolunteerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class UserDao {

    @Autowired
    private UserEntityRepository userEntityRepository;

    @Autowired
    private VolunteerRepository volunteerRepository;

    public int registerNewUserMethod(String firstName, String secondName, String username, String email, String password) {
        return userEntityRepository.registerNewUser(firstName, secondName, username, email, password);
    }

    public int registerNewVolunteer(boolean isAvailable, String skills, Long userId, int completedTasksCount) {
        return volunteerRepository.registerNewVolunteer(isAvailable, skills, userId, completedTasksCount);
    }

    public List<String> checkUserEmail(String email) {
        return userEntityRepository.checkUserEmail(email);
    }

    public String checkPasswordByEmail(String email) {
        return userEntityRepository.checkPasswordByEmail(email);
    }

    public UserEntity getUserDetailsByEmail(String email) {
        return userEntityRepository.getUserDetails(email);
    }

    public List<UserEntity> getAllUsers() {
        List<UserEntity> userEntities = new ArrayList<>();
        Streamable.of(userEntityRepository.findAll())
                .forEach(userEntities::add);
        return userEntities;
    }

    public UserEntity getUserByEmail(String email) {
        return userEntityRepository.getUser(email);
    }

    public boolean isVolunteer(Long id) {
        return volunteerRepository.checkAvailableById(id);
    }

    public List<String> getVolunteerSkills(Long id) {
        Volunteer volunteer = volunteerRepository.getVolunteer(id);
        List<String> skills = new ArrayList<>(Arrays.asList(volunteer.getSkills().split(" ")));
        return skills;
    }
}
