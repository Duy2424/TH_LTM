package bt1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class MyConnection {

    // 4 thong tin ket noi (XAMPP mac dinh: user root, mat khau rong)
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3006/Th_LTM"
            + "?useUnicode=true&characterEncoding=UTF-8";
    private static final String USER = "root";
    private static final String PASS = "";

    // Ham mo ket noi, cac lop khac goi: MyConnection.getConnection()
    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName(DRIVER);                               // nap driver tu file jar
            conn = DriverManager.getConnection(URL, USER, PASS); // mo ket noi
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Chua them thu vien MySQL (file .jar)!\n" + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Loi ket noi CSDL!\n" + e.getMessage());
        }
        return conn;
    }

    // Chay thu: chuot phai file -> Run File
    public static void main(String[] args) {
        Connection conn = getConnection();
        if (conn != null) {
            System.out.println("Ket noi thanh cong!");
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Ket noi that bai!");
        }
    }
}