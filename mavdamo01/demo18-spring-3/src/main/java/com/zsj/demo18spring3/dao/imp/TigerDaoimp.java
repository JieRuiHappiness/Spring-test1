package com.zsj.demo18spring3.dao.imp;

import com.zsj.demo18spring3.dao.api.TigerDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
@Repository
public class TigerDaoimp implements TigerDao {
    @Autowired
    DataSource dataSource;
    @Autowired
    JdbcTemplate jdbcTemplate;

    public void test1() throws SQLException {
        Connection connection = dataSource.getConnection();
        System.out.println("****链接对象********:" +connection);
    }

    public void updata(int tigerId,String tigerName){
        String sql = "update t_tiger set tiger_name=? where tiger_id=?";
        if (tigerId == 5) {
            throw new RuntimeException("揍死你！！！");
        }
        jdbcTemplate.update(sql, tigerName, tigerId);
    }

}
