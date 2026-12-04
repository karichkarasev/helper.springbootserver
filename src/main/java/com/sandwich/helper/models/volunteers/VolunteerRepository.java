package com.sandwich.helper.models.volunteers;

import com.sandwich.helper.models.users.UserEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface VolunteerRepository extends CrudRepository<Volunteer, Integer> {

    @Query(value = "SELECT is_available FROM volunteers WHERE user_id = :id", nativeQuery = true)
    boolean checkAvailableById(@Param("id") Long id);

    @Query(value = "SELECT * FROM volunteers WHERE user_id = :id", nativeQuery = true)
    Volunteer getVolunteer(@Param("email") Long id);

    @Transactional
    @Modifying
    @Query(value = "INSERT INTO volunteers (is_available, skills, user_id, completed_tasks) VALUES (:is_available, :skills, :user_id, :completed_tasks)", nativeQuery = true)
    int registerNewVolunteer(@Param("is_available") boolean isAvailable,
                             @Param("skills") String skills,
                             @Param("user_id") Long userId,
                             @Param("completed_tasks") int completedTasksCount);
}
