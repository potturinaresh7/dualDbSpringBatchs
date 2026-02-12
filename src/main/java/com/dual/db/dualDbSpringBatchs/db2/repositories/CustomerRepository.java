package com.dual.db.dualDbSpringBatchs.db2.repositories;

import com.dual.db.dualDbSpringBatchs.db2.entities.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerEntity,Long> {

}
