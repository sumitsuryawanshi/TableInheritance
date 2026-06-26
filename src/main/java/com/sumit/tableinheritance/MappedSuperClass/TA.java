package com.sumit.tableinheritance.MappedSuperClass;

import jakarta.persistence.Entity;
import jakarta.persistence.MappedSuperclass;

@Entity(name = "ms_ta")
public class TA extends User{
    private Integer helpRequest;
}
