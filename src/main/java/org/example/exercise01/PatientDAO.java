package org.example.exercise01;

import org.example.connet.DBContext;
import org.example.exercise04.InputValidator;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class PatientDAO {

    public void getAllPatients() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBContext.getConnection();

            String sql = "SELECT patient_id, full_name, date_of_birth, diagnosis FROM patients";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("patient_id") + " | " +
                                rs.getString("full_name") + " | " +
                                rs.getDate("date_of_birth") + " | " +
                                rs.getString("diagnosis")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            DBContext.closeConnection(conn);
        }
    }

    public void insertPatient(String fullName, String dob, String diagnosis) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = DBContext.getConnection();

            String sql = "INSERT INTO patients(full_name, date_of_birth, diagnosis) VALUES (?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, fullName);
            ps.setString(2, dob);
            ps.setString(3, diagnosis);

            int rows = ps.executeUpdate();
            System.out.println("Đã thêm " + rows + " bệnh nhân");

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

    public void findPatientById(String inputId){
        Connection conn = null;
        Statement stm = null;
        ResultSet rs =null;

        try{
            conn = DBContext.getConnection();
            stm = conn.createStatement();

            String safeInput = InputValidator.sanitizeInput(inputId);

            String sql = "SELECT * FROM Patients WHERE patient_id = '" + safeInput +"'";
            rs = stm.executeQuery(sql);

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("Mã BN: " + rs.getString("patient_id"));
                System.out.println("Tên BN: " + rs.getString("full_name"));
            }

            if (!found) {
                System.out.println("Không tìm thấy bệnh nhân với mã: " + safeInput);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            try {
                if (rs != null) rs.close();
                if (stm != null) rs.close();
            }catch (Exception e){
                e.printStackTrace();
            }

            DBContext.closeConnection(conn);
        }
    }
}