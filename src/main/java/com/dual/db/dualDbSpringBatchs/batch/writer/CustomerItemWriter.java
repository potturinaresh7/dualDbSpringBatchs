package com.dual.db.dualDbSpringBatchs.batch.writer;

import com.dual.db.dualDbSpringBatchs.db2.entities.CustomerEntity;
import com.dual.db.dualDbSpringBatchs.db2.repositories.CustomerRepository;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.stereotype.Component;


@Component
public class CustomerItemWriter implements ItemWriter<CustomerEntity> {

    private final CustomerRepository repository;

    public CustomerItemWriter(CustomerRepository repository) {
        this.repository = repository;
    }

   /* @Override
    public void write(List<? extends CustomerEntity> items) {
        repository.saveAll(items);
    }*/

    @Override
    public void write(Chunk<? extends CustomerEntity> chunk) throws Exception {
        repository.saveAll(chunk);
    }
}

