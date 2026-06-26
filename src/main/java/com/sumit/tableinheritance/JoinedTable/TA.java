package com.sumit.tableinheritance.JoinedTable;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;

@Entity(name = "jt_ta")
@PrimaryKeyJoinColumn(name = "ta_id")
public class TA extends User {
    private Integer helpRequest;
}
