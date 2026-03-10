/*package RMIATM;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class SQLServer_Connection {
    public Connection getConnection() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            String URL = "jdbc:sqlserver://DESKTOP-HUHT534\\SQLSERVER:1433;databaseName=quanlitaikhoan;encrypt=false;trustServerCertificate=true;";
            String user = "sa";
            String password = "123";
            
            // PHẢI TRUYỀN USER & PASSWORD VÀO getConnection
            Connection con = DriverManager.getConnection(URL, user, password);
            return con;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.toString(), "Lỗi kết nối SQL Server", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}*/


package RMIATM;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:sqlserver://DESKTOP-HUHT534\\SQLSERVER:1433;databaseName=quanlitaikhoan;encrypt=false;trustServerCertificate=true;"; // tên DB của bạn
    private static final String USER = "sa"; // tài khoản
    private static final String PASS = "123";     // mật khẩu

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}