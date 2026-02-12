package com.dual.db.dualDbSpringBatchs.batch.processor;

import com.dual.db.dualDbSpringBatchs.db1.entities.UserEntity;
import com.dual.db.dualDbSpringBatchs.db2.entities.CustomerEntity;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
public class UserToCustomerProcessor
        implements ItemProcessor<UserEntity, CustomerEntity> {

    @Override
    public CustomerEntity process(UserEntity user) {
        CustomerEntity customer = new CustomerEntity();
        customer.setId(user.getId());
        customer.setFullName(user.getName().toUpperCase());
        customer.setContactEmail(user.getEmail());
        return customer;
    }
}

