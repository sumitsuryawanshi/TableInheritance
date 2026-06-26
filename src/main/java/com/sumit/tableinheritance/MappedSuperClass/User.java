package com.sumit.tableinheritance.MappedSuperClass;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

import java.util.UUID;

@MappedSuperclass
public abstract class User {
    @Id
    private UUID id;

    private String name;
}
