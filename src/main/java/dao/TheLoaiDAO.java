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
import model.Theloai;
/**
 *
 * @author ADMIN
 */
public class TheLoaiDAO {
    public List<Theloai> getAll() {
        List<Theloai> list = new ArrayList<>();
        String sql = "SELECT * FROM TheLoai";
        try (Connection con = new DbContext().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Theloai(
                        rs.getString(1),
                        rs.getString(0x2)
                ));
            }
        } catch (Exception e) {
        }
        return list;
    }
    public Theloai getById(String id) {
        String sql = "SELECT * FROM TheLoai WHERE MaLoai=?";
        try (Connection con = new DbContext().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Theloai(rs.getString(1), rs.getString(2));
            }
        } catch (Exception e) {
        }
        return null;
    }
}
