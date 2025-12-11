package oraclejdbcexample;

//  https://www.oracle.com/technetwork/database/enterprise-edition/wp-oracle-jdbc-thin-ssl-130128.pdf

import java.sql.*;

public class OracleJDBCExample1 {

    public static void main(String[] argv) {
        System.out.println("-------- Oracle JDBC Connection Testing ------");
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            System.out.println("Where is your Oracle JDBC Driver?");
            e.printStackTrace();
            return;
        }

        System.out.println("Oracle JDBC Driver Registered!");
        Connection connection = null;

        try {
            connection = DriverManager.getConnection(
                    "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcps)(HOST=ushdbsq00004c0.tfayd.com)(PORT=16000))(CONNECT_DATA=(SERVICE_NAME=q093.tfayd.com)))", "TK_TIB", "TK_TIB_12c_q093_dht");
            if (connection != null) {
            System.out.println("Secure connection is Successful!");
        } else {
            System.out.println("Failed to make Secure connection!");
        }
        } catch (SQLException e) {

            System.out.println("Secure Connection Failed! Check output console");
            e.printStackTrace();
            
        }
        try {
                connection = DriverManager.getConnection(
                        "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcp)(HOST=ushdbsq00004c0.tfayd.com)(PORT=16000))(CONNECT_DATA=(SERVICE_NAME=q093.tfayd.com)))", "TK_TIB", "TK_TIB_12c_q093_dht");
                if (connection != null) {
            System.out.println("Non-Secure connection is Successful!");
        } else {
            System.out.println("Failed to make Non-Secure connection!");
        }
            } catch (SQLException ex) {

                System.out.println("Non-Secure Connection Failed! Check output console");
                ex.printStackTrace();
            }
    }
}
