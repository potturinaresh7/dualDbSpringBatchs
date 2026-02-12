package com.dual.db.dualDbSpringBatchs.config;

import com.dual.db.dualDbSpringBatchs.db1.entities.UserEntity;
import com.dual.db.dualDbSpringBatchs.db2.entities.CustomerEntity;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.batch.infrastructure.item.database.JpaPagingItemReader;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableBatchProcessing
public class BatchConfig
{

    @Bean
    public Job userMigrationJob(JobRepository jobRepository, Step step)
    {
        return new JobBuilder("userMigration",jobRepository)
                .start(step)
                .build();
    }

    @Bean
    public Step step(JobRepository jobRepository,
                     PlatformTransactionManager transactionManager,
                     ItemReader<UserEntity> reader,
                     ItemProcessor<UserEntity, CustomerEntity> processor,
                     ItemWriter<CustomerEntity> writer){
        return new StepBuilder("step",jobRepository)
                .<UserEntity,CustomerEntity>chunk(5)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .transactionManager(transactionManager)
                .build();
    }

    @Bean
    public JpaPagingItemReader<UserEntity> reader(
            @Qualifier("entityManagerFactory")EntityManagerFactory emf
            ){
        JpaPagingItemReader<UserEntity> reader = new JpaPagingItemReader<>(emf);
        reader.setEntityManagerFactory(emf);
        reader.setQueryString("SELECT u FROM UserEntity u");
        reader.setPageSize(10);

        return reader;
    }

}
