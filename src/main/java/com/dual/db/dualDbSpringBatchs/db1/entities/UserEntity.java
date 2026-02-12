package com.dual.db.dualDbSpringBatchs.db1.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Entity
@NoArgsConstructor
@Table(name = "USER_ENTITY")
public class UserEntity
{
    public UserEntity( String uName, String uStatus) {

        this.name = uName;
        this.email = uStatus;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String email;
}
