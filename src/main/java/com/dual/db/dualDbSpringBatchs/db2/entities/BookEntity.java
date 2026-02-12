package com.dual.db.dualDbSpringBatchs.db2.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class BookEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long bId;
    private String bName;
    private String bDesc;

    public BookEntity( String bName, String bDesc) {
       // this.bId = bId;
        this.bName = bName;
        this.bDesc = bDesc;
    }


}
