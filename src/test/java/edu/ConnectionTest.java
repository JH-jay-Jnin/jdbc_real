package edu;

import edu.common.JDBCUtil;
import org.junit.jupiter.api.Test;

import java.sql.Connection;


public class ConnectionTest {

    @Test
    public void testConnection() {
        Connection conn = JDBCUtil.getConnection();
        System.out.println(conn);
    }
}
