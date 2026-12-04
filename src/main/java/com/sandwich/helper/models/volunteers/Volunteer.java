package com.sandwich.helper.models.volunteers;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name="volunteers")
public class Volunteer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private long user_id;
    private boolean is_available;
    private String skills;
    private int completed_tasks;

    public long getUserid() {
        return user_id;
    }

    public void setUserid(long user_id) {
        this.user_id = user_id;
    }

    public boolean isAvailable() {
        return is_available;
    }

    public void setAvailable(boolean is_available) {
        this.is_available = is_available;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public int getCompletedTasks() {
        return completed_tasks;
    }

    public void setCompletedTasks(int completed_tasks) {
        this.completed_tasks = completed_tasks;
    }
}
