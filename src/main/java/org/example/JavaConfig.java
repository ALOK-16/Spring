package org.example;

import org.example.springjdbc.dao.StudentDao;
import org.example.springjdbc.dao.StudentDaoImplementation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.logging.Logger;

@Configuration
@ComponentScan(basePackages = "org.example.springjdbc.dao")
public class JavaConfig
{
    @Bean("ds")
    public DriverManagerDataSource getDataSource()
    {
        DriverManagerDataSource ds=new DriverManagerDataSource();
        ds.setDriverClassName("com.mysql.jdbc..Driver");
        ds.setUrl("jdbc:mysql://127.0.0.1:3306/SPRING_JDBC");
        ds.setUsername("root");
        ds.setPassword("HARENDRA@5");
        return ds;
    }
    @Bean("jdbcTemplate")
    public JdbcTemplate getTemplate()
    {
        JdbcTemplate jdbcTemplate=new JdbcTemplate();
        jdbcTemplate.setDataSource(getDataSource());
        return jdbcTemplate;
    }
    @Bean
    public StudentDao getStudentDao()
    {
         StudentDaoImplementation studentDaoImplementation = new StudentDaoImplementation();
         studentDaoImplementation.setJdbcTemplate(getTemplate());
         return studentDaoImplementation;
    }
}