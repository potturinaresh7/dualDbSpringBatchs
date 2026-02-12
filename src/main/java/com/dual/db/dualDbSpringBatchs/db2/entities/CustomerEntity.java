package com.dual.db.dualDbSpringBatchs.db2.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "customers")
@Getter
@Setter
public class CustomerEntity {
    @Id
    private Long id;
    private String fullName;
    private String contactEmail;
}

