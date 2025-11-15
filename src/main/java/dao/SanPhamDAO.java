/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import context.DbContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.SanPham;
/**
 *
 * @author ADMIN
 */
public class SanPhamDAO {

    public List<SanPham> getTop6Sale() {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT TOP 6 * FROM SanPham WHERE KhuyenMai > 0 ORDER BY KhuyenMai DESC";

        try (Connection con = new DbContext().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new SanPham(
                        rs.getString("MaSP"),
                        rs.getString("TenSP"),
                        rs.getDouble("DonGia"),
                        rs.getString("Hinh"),
                        rs.getString("MaLoai"),
                        rs.getString("NgayCapNhat"),
                        rs.getInt("KhuyenMai")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<SanPham> getByCategory(String maLoai) {
        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham WHERE MaLoai=?";

        try (Connection con = new DbContext().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maLoai);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new SanPham(
                        rs.getString("MaSP"),
                        rs.getString("TenSP"),
                        rs.getDouble("DonGia"),
                        rs.getString("Hinh"),
                        rs.getString("MaLoai"),
                        rs.getString("NgayCapNhat"),
                        rs.getInt("KhuyenMai")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Object getTop6() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
