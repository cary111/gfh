package com.example.ecommerce.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@Configuration
public class DataSourceConfig {

    @Value("${spring.datasource.url}")
    private String datasourceUrl;

    @Value("${spring.datasource.driver-class-name:}")
    private String driverClassName;

    @Bean
    public DataSource dataSource() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(datasourceUrl);
        if (driverClassName != null && !driverClassName.isEmpty()) {
            config.setDriverClassName(driverClassName);
        }
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(5);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);
        
        HikariDataSource dataSource = new HikariDataSource(config);
        
        // Initialize SQLite schema
        if (datasourceUrl != null && datasourceUrl.startsWith("jdbc:sqlite:")) {
            try {
                Connection conn = DriverManager.getConnection(datasourceUrl);
                Statement stmt = conn.createStatement();
                ClassLoader classLoader = getClass().getClassLoader();
                java.io.InputStream is = classLoader.getResourceAsStream("schema.sql");
                if (is != null) {
                    String schema = new String(is.readAllBytes());
                    String[] statements = schema.split(";");
                    for (String sql : statements) {
                        sql = sql.trim();
                        if (!sql.isEmpty()) {
                            stmt.execute(sql);
                        }
                    }
                }
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        return dataSource;
    }

}