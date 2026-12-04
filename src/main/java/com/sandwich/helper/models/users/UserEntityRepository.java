package com.sandwich.helper.models.users;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserEntityRepository extends CrudRepository<UserEntity, Integer> {

    @Query(value = "SELECT email FROM users WHERE email = :email", nativeQuery = true)
    List<String> checkUserEmail(@Param("email") String email);

    @Query(value = "SELECT password FROM users WHERE email = :email", nativeQuery = true)
    String checkPasswordByEmail(@Param("email") String email);

    @Query(value = "SELECT * FROM users WHERE email = :email", nativeQuery = true)
    UserEntity getUserDetails(@Param("email") String email);

    @Transactional
    @Modifying
    @Query(value = "INSERT INTO users(first_name, second_name, username, email, password) VALUES(:first_name, :second_name, :username, :email, :password)", nativeQuery = true)
    int registerNewUser(@Param("first_name") String firstName,
                        @Param("second_name") String secondName,
                        @Param("username") String fullName,
                        @Param("email") String email,
                        @Param("password") String password);
    @Query(value = "SELECT * FROM users WHERE email = :email", nativeQuery = true)
    UserEntity getUser(@Param("email") String email);
}
