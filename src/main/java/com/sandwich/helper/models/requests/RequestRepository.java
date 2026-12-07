package com.sandwich.helper.models.requests;

import com.sandwich.helper.models.categories.Category;
import com.sandwich.helper.models.users.UserEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface RequestRepository
        extends JpaRepository<Request, Long> {

    @Transactional
    @Modifying
    @Query(value = "INSERT INTO requests(client_id, category_id, title, description, address, latitude, longitude, estimated_minutes, status, created_at) " +
            "VALUES(:client_id, :category_id, :title, :description, :address, :latitude, :longitude, :estimated_minutes, :status, :created_at)",
            nativeQuery = true)
    int createNewRequest(@Param("client_id") long client_id,
                         @Param("category_id") int category_id,
                         @Param("title") String title,
                         @Param("description") String description,
                         @Param("address") String address,
                         @Param("latitude") float latitude,
                         @Param("longitude") float longitude,
                         @Param("estimated_minutes") int estimated_minutes,
                         @Param("status") String status,
                         @Param("created_at") String date);

    @Query(value = "SELECT * FROM requests WHERE client_id = :client_id", nativeQuery = true)
    List<Request> getRequestsById(@Param("client_id") long client_id);

    @Query(value = "SELECT status FROM requests WHERE id = :request_id", nativeQuery = true)
    String getRequestStatus(@Param("request_id") long request_id);

    @Modifying
    @Transactional
    @Query(value = "UPDATE requests SET volunteer_id = :volunteer_id WHERE id = :request_id", nativeQuery = true)
    void setVolunteer(@Param("volunteer_id") Long volunteer_id,
                      @Param("request_id") Long request_id);

}
