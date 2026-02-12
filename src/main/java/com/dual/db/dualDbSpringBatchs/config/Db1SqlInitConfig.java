package com.dual.db.dualDbSpringBatchs.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.DataSourceInitializer;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;

import javax.sql.DataSource;

@Configuration
public class Db1SqlInitConfig {

    @Bean
    public DataSourceInitializer db1DataSourceInitializer(
            @Qualifier("dataSource") DataSource dataSource) {

        ResourceDatabasePopulator populator =
                new ResourceDatabasePopulator();

        populator.addScript(
                new ClassPathResource("schema-db1.sql"));
        populator.addScript(
                new ClassPathResource("data-db1.sql"));

        DataSourceInitializer initializer =
                new DataSourceInitializer();
        initializer.setDataSource(dataSource);
        initializer.setDatabasePopulator(populator);

        return initializer;
    }
}

