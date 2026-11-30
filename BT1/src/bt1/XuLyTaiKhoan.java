/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bt1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class XuLyTaiKhoan {

    // Kiem tra ho ten da co trong bang chua (tranh dang ky trung)
    public boolean kiemTraTonTai(String hoten) {
        String sql = "SELECT username FROM taikhoan WHERE username = ?";
        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hoten);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();          // co dong ket qua -> da ton tai
            }
        } catch (SQLException | NullPointerException e) {
            System.out.println("Loi kiemTraTonTai: " + e.getMessage());
            return false;
        }
    }

    // Dang ky: them 1 tai khoan moi, tra ve true neu thanh cong
    public boolean dangKy(String hoten, String matkhau, String duongdan, int quyen) {
        String sql = "INSERT INTO taikhoan (username, password, path, permission) VALUES (?, ?, ?, ?)";
        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hoten);
            ps.setString(2, matkhau);
            ps.setString(3, duongdan);
            ps.setInt(4, quyen);
            return ps.executeUpdate() > 0; // so dong them duoc > 0 -> thanh cong
        } catch (SQLException | NullPointerException e) {
            System.out.println("Loi dangKy: " + e.getMessage());
            return false;
        }
    }

    // Dang nhap: dung ho ten + mat khau thi tra ve true
    public boolean dangNhap(String hoten, String matkhau) {
        String sql = "SELECT * FROM taikhoan WHERE username = ? AND password = ?";
        try (Connection conn = MyConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hoten);
            ps.setString(2, matkhau);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();          // tim thay -> dung tai khoan
            }
        } catch (SQLException | NullPointerException e) {
            System.out.println("Loi dangNhap: " + e.getMessage());
            return false;
        }
    }

    // Chay thu: chuot phai file -> Run File
    public static void main(String[] args) {
        XuLyTaiKhoan xl = new XuLyTaiKhoan();
        System.out.println("Dang ky: " + xl.dangKy("test", "123", "C:/", 3));
        System.out.println("Dang nhap dung: " + xl.dangNhap("test", "123"));
        System.out.println("Dang nhap sai: " + xl.dangNhap("test", "sai"));
    }
}
