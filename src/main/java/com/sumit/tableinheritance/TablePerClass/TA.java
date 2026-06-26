package com.sumit.tableinheritance.TablePerClass;

import jakarta.persistence.Entity;

@Entity(name = "tpc_ta")
public class TA extends User{
    private Integer helpRequest;
}
