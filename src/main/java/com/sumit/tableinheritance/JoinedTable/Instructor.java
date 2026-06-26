package com.sumit.tableinheritance.JoinedTable;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;

@Entity(name = "jt_instructors")
@PrimaryKeyJoinColumn(name="instructor_id")
public class Instructor extends User {
    private Integer rating;
}
