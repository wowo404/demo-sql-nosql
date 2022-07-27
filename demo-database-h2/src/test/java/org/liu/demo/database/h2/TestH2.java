package org.liu.demo.database.h2;

import org.h2.jdbcx.JdbcConnectionPool;
import org.junit.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.*;

@SpringBootTest
public class TestH2 {

    @Test
    public void test1() {
        JdbcConnectionPool cp = JdbcConnectionPool.create("jdbc:h2:tcp://localhost/~/test", "sa", "");
        try {
            Connection conn = cp.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("select * from test");
            while (rs.next()) {
                System.out.println(rs.getInt("ID") + "----" + rs.getString("NAME"));
            }
            rs.close();
            stmt.close();
            conn.close();
            cp.dispose();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void test2() {
        try {
            Class.forName("org.h2.Driver");
            Connection conn = DriverManager.getConnection("jdbc:h2:tcp://localhost/~/new", "sa", "");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("select * from test");
            while (rs.next()) {
                System.out.println(rs.getInt("ID") + "----" + rs.getString("NAME"));
            }
            rs.close();
            stmt.close();
            conn.close();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}
