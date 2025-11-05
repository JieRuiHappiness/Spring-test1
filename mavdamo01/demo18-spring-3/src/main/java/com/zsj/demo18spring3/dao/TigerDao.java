package com.zsj.demo18spring3.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
@Repository
public class TigerDao {
    @Autowired
    DataSource dataSource;
    @Autowired
    JdbcTemplate jdbcTemplate;

    public void test1() throws SQLException {
        Connection connection = dataSource.getConnection();
        System.out.println("****链接对象********:" +connection);
    }

    public void updata(){

    }

}
