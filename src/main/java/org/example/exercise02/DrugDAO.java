package org.example.exercise02;

import org.example.connet.DBContext;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DrugDAO {
    public void createDatabaseAndTable() {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBContext.getConnection();

            String sql = "CREATE DATABASE IF NOT EXISTS Pharmacy";
            ps = conn.prepareStatement(sql);
            ps.executeUpdate();
            ps.close();

            conn.close();
            conn = DBContext.getPharmacyConnection();

            sql = "CREATE TABLE IF NOT EXISTS drugs (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "medicine_name VARCHAR(100) NOT NULL, " +
                    "stock INT NOT NULL" +
                    ")";
            ps = conn.prepareStatement(sql);
            ps.executeUpdate();

            System.out.println("Tạo database và bảng thành công!");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            DBContext.closeConnection(conn);
        }
    }

    public void getAllDrugs()  {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try{
            conn = DBContext.getPharmacyConnection();

            String sql = "SELECT medicine_name, stock FROM drugs";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while(rs.next()){
                System.out.println("Thuốc: " + rs.getNString("medicine_name"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                if(rs != null) rs.close();
                if (ps != null) ps.close();
            }catch (Exception e){
                e.printStackTrace();
            }
            DBContext.closeConnection(conn);
        }

    }

    public void insertDrug(String medicine_name, int stock) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBContext.getPharmacyConnection();

            String sql = "INSERT INTO drugs (medicine_name, stock) VALUES (?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, medicine_name);
            ps.setInt(2, stock);


            int rows = ps.executeUpdate();
            System.out.println("Đã thêm " + rows);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (ps != null) ps.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            DBContext.closeConnection(conn);
        }
    }

}
