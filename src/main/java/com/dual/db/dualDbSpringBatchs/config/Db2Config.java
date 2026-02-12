package com.dual.db.dualDbSpringBatchs.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        entityManagerFactoryRef ="bookEntityManagerFactory" ,
        transactionManagerRef = "bookTransactionManager",
        basePackages = {"com.dual.db.dualDbSpringBatchs.db2.repositories"})
public class Db2Config {

    @Bean(name="bookDataSource")
    @ConfigurationProperties(prefix = "spring.datasource.db2")
    public DataSource dataSource(){
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "bookEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean bookEntityManagerFactory(
            EntityManagerFactoryBuilder builder, @Qualifier("bookDataSource") DataSource dataSource)
    {
        return builder.dataSource(dataSource)
                .packages("com.dual.db.dualDbSpringBatchs.db2.entities")
                .persistenceUnit("book")
                .build();
    }

    @Bean(name = "bookTransactionManager")
    public PlatformTransactionManager bookTransactionManager(@Qualifier("bookEntityManagerFactory")EntityManagerFactory emf1)
    {
        return new JpaTransactionManager(emf1);
    }
}
