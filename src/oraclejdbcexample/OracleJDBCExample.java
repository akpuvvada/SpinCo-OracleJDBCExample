package oraclejdbcexample;

//  https://www.oracle.com/technetwork/database/enterprise-edition/wp-oracle-jdbc-thin-ssl-130128.pdf
import java.security.Security;
import java.sql.*;
import java.util.Properties;

public class OracleJDBCExample {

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

        {
            Security.insertProviderAt(new oracle.security.pki.OraclePKIProvider(), 3);
        }

        Properties dbProps = new Properties();
        {
            dbProps.setProperty("user", "TK_TIB");
            dbProps.setProperty("password", "TK_TIB_19c_Q050_eoh");
            dbProps.setProperty("oracle.jdbc.Trace", "true");
            dbProps.setProperty("oracle.net.wallet_location", "(SOURCE=(METHOD=file)(METHOD_DATA=(DIRECTORY=D:/Anil/WS/Java/SpinCo/OracleJDBCExample/Certs/QA)))");
            dbProps.setProperty("oracle.net.ssl_server_dn_match", "true");
        }

        try {
            connection = DriverManager.getConnection(
                    //"jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcps)(HOST=ecldblq00059c0.bwt3.com)(PORT=17001))(CONNECT_DATA=(SERVICE_NAME=q00050.bwt3.com)))", "TK_TIB", "TK_TIB_19c_Q050_eoh");
                    //"jdbc:oracle:thin:@(DESCRIPTION = (ADDRESS_LIST = (ADDRESS = (PROTOCOL = TCPS)(HOST =ecldblq00059c0.bwt3.com)(PORT = 17001))) (SECURITY=(SSL_SERVER_DN_MATCH = yes)(CONNECT_DATA = (SERVER = DEDICATED) (SERVICE_NAME = q00050.bwt3.com))))");
                    //"jdbc:oracle:thin:@(DESCRIPTION = (ADDRESS = (PROTOCOL = TCPS)(HOST =ecldblq00059c0.bwt3.com)(PORT = 17001)) (SECURITY=(SSL_SERVER_DN_MATCH = yes)(CONNECT_DATA = (SERVER = DEDICATED) (SERVICE_NAME = q00050.bwt3.com))))");
                    //"jdbc:oracle:thin:@(DESCRIPTION = (ADDRESS = (PROTOCOL = TCPS)(HOST =ecldblq00059c0.bwt3.com)(PORT = 17001)) (CONNECT_DATA = (SERVER = DEDICATED)(SERVICE_NAME = q00050.bwt3.com)) (SECURITY=(SSL_SERVER_DN_MATCH = false))) (SOURCE=(METHOD=file)(METHOD_DATA=(DIRECTORY=D:/Anil/WS/Java/SpinCo/OracleJDBCExample/Certs/QA)))");
                    //"jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcps)(HOST=ecldblq00059c0.bwt3.com)(PORT=17001))(CONNECT_DATA=(SERVER=DEDICATED)(SERVICE_NAME=q00050.bwt3.com))(SECURITY=(SSL_SERVER_DN_MATCH=false))) (SOURCE=(METHOD=file)(METHOD_DATA=(DIRECTORY=D:/Anil/WS/Java/SpinCo/OracleJDBCExample/Certs/QA)))", "TK_TIB", "TK_TIB_19c_Q050_eoh");
                    //"jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcps)(HOST=ecldblq00059c0.bwt3.com)(PORT=17001))(CONNECT_DATA=(SERVER=DEDICATED)(SERVICE_NAME=q00050.bwt3.com))(SECURITY=(SSL_SERVER_DN_MATCH=yes)))", dbProps);
                    //"jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcps)(HOST=ecldblq00059c0.bwt3.com)(PORT=17001))(CONNECT_DATA=(SERVER=DEDICATED)(SERVICE_NAME=q00050.bwt3.com))(SECURITY=(SSL_SERVER_DN_MATCH=no)))", dbProps);
                    //"jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcps)(HOST=ecldblq00059c0.bwt3.com)(PORT=17001))(CONNECT_DATA=(SERVICE_NAME=q00050.bwt3.com))(SECURITY=(SSL_SERVER_CERT_DN=\"CN=BWT3.COM,O=Spark Media Holdings LLC,C=US\")))", dbProps);
                    //"jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcps)(HOST=ecldblq00059c0.bwt3.com)(PORT=17001))(CONNECT_DATA=(SERVICE_NAME=q00050.bwt3.com))(SECURITY=(SSL_SERVER_CERT_DN=\"CN=Enterprise Issuing TLS,O=Spark Media Holdings LLC,C=US\")))", dbProps);
                    //"jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcps)(HOST=ecldblq00059c0.bwt3.com)(PORT=17001))(CONNECT_DATA=(SERVICE_NAME=q00050.bwt3.com))(SECURITY=(SSL_SERVER_CERT_DN=\"CN=ecldblq00059c0.BWT3.COM,O=Spark Media Holdings LLC,C=US\")))", dbProps);
                    //"jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcps)(HOST=ecldblq00059c0.bwt3.com)(PORT=17001))(CONNECT_DATA=(SERVICE_NAME=q00050.bwt3.com))(SECURITY=(SSL_SERVER_CERT_DN=\"CN=ecldblq00059c0-CA,O=q00050,C=US\")))", dbProps);
                    //"jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcps)(HOST=ecldblq00059c0.bwt3.com)(PORT=17001)) (SECURITY=(ssl_server_cert_dn=O=Spark Media Holdings, LLC,CN=ecldblq00059c0-CA)(CONNECT_DATA=(SERVER=DEDICATED)(SERVICE_NAME=q00050.bwt3.com))))", dbProps);
                    //"jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcps)(HOST=ecldblq00059c0.bwt3.com)(PORT=17001)) (SECURITY=(ssl_server_cert_dn=CN=Enterprise Issuing TLS, O=Spark Media Holdings LLC, C=US)(CONNECT_DATA=(SERVER=DEDICATED)(SERVICE_NAME=q00050.bwt3.com))))", dbProps);
                    //"jdbc:oracle:thin:@q00050_ssl?TNS_ADMIN=D:/Softwares/sqlplus/instantclient_23_8/network/admin", dbProps);
                    //"jdbc:oracle:thin:@(DESCRIPTION = (ADDRESS = (PROTOCOL = TCPS)(HOST = ecldblq00059c0.bwt3.com)(PORT = 17001))(CONNECT_DATA = (SERVER = DEDICATED)(SERVICE_NAME = q00050.bwt3.com))(SECURITY = (SSL_SERVER_DN_MATCH = yes)))", dbProps);
                    "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=TCPS)(HOST=ecldblq00059c0.bwt3.com)(PORT=17001))(CONNECT_DATA=(SERVER=DEDICATED)(SERVICE_NAME=q00050.bwt3.com))(SECURITY=(SSL_SERVER_DN_MATCH=yes)))", dbProps);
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
                    "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS=(PROTOCOL=tcp)(HOST=ecldblq00059c0.bwt3.com)(PORT=16000))(CONNECT_DATA=(SERVICE_NAME=q00050.bwt3.com)))", "TK_TIB", "TK_TIB_19c_Q050_eoh");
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
