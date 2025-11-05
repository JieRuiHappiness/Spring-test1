package com.zsj.demo18spring3;

import com.zsj.demo18spring3.service.api.TigerService;
import org.junit.jupiter.api.AutoClose;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

@SpringBootTest
class Demo18Spring3ApplicationTests {
    @Autowired
    TigerService tigerService;

    @Test
    public void test1() throws SQLException {
       tigerService.updata(24,"小老虎");
    }

}
