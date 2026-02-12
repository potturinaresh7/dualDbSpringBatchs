package com.dual.db.dualDbSpringBatchs.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.DataSourceInitializer;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;

import javax.sql.DataSource;

@Configuration
public class Db2SqlInitConfig {

    @Bean
    public DataSourceInitializer db2DataSourceInitializer(
            @Qualifier("bookDataSource") DataSource dataSource) {

        ResourceDatabasePopulator populator =
                new ResourceDatabasePopulator();

        populator.addScript(
                new ClassPathResource("schema-db2.sql"));

        DataSourceInitializer initializer =
                new DataSourceInitializer();
        initializer.setDataSource(dataSource);
        initializer.setDatabasePopulator(populator);

        return initializer;
    }
}

