package org.example.exercise05.model;


import model.Doctor;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DoctorDAO {

    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT doctor_id, full_name, specialty FROM Doctors ORDER BY doctor_id";

        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Doctor doctor = new Doctor();
                doctor.setDoctorId(rs.getString("doctor_id"));
                doctor.setFullName(rs.getString("full_name"));
                doctor.setSpecialty(rs.getString("specialty"));
                doctors.add(doctor);
            }

        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy danh sách bác sĩ: " + e.getMessage());
        }

        return doctors;
    }

    public boolean insertDoctor(Doctor doctor) throws SQLException {
        String sql = "INSERT INTO Doctors(doctor_id, full_name, specialty) VALUES (?, ?, ?)";

        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctor.getDoctorId());
            ps.setString(2, doctor.getFullName());
            ps.setString(3, doctor.getSpecialty());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean existsById(String doctorId) {
        String sql = "SELECT 1 FROM Doctors WHERE doctor_id = ?";

        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctorId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Lỗi khi kiểm tra mã bác sĩ: " + e.getMessage());
        }

        return false;
    }

    public Map<String, Integer> countDoctorsBySpecialty() {
        Map<String, Integer> stats = new LinkedHashMap<>();
        String sql = "SELECT specialty, COUNT(*) AS total FROM Doctors GROUP BY specialty ORDER BY specialty";

        try (Connection conn = DBContext.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String specialty = rs.getString("specialty");
                int total = rs.getInt("total");
                stats.put(specialty, total);
            }

        } catch (SQLException e) {
            System.out.println("Lỗi khi thống kê chuyên khoa: " + e.getMessage());
        }

        return stats;
    }
}