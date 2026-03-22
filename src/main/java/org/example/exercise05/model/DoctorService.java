package org.example.exercise05.model;

import model.Doctor;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class DoctorService {
    private final DoctorDAO doctorDAO = new DoctorDAO();

    public List<Doctor> getAllDoctors() {
        return doctorDAO.getAllDoctors();
    }

    public String addDoctor(Doctor doctor) {
        if (doctor.getDoctorId() == null || doctor.getDoctorId().trim().isEmpty()) {
            return "Mã bác sĩ không được để trống.";
        }

        if (doctor.getFullName() == null || doctor.getFullName().trim().isEmpty()) {
            return "Họ tên bác sĩ không được để trống.";
        }

        if (doctor.getSpecialty() == null || doctor.getSpecialty().trim().isEmpty()) {
            return "Chuyên khoa không được để trống.";
        }

        if (doctor.getDoctorId().length() > 10) {
            return "Mã bác sĩ không được vượt quá 10 ký tự.";
        }

        if (doctor.getFullName().length() > 100) {
            return "Họ tên không được vượt quá 100 ký tự.";
        }

        if (doctor.getSpecialty().length() > 50) {
            return "Chuyên khoa không được vượt quá 50 ký tự.";
        }

        if (doctorDAO.existsById(doctor.getDoctorId())) {
            return "Mã bác sĩ đã tồn tại. Vui lòng nhập mã khác.";
        }

        try {
            boolean inserted = doctorDAO.insertDoctor(doctor);
            return inserted ? "Thêm bác sĩ thành công." : "Thêm bác sĩ thất bại.";
        } catch (SQLException e) {
            return "Lỗi SQL khi thêm bác sĩ: " + e.getMessage();
        }
    }

    public Map<String, Integer> countDoctorsBySpecialty() {
        return doctorDAO.countDoctorsBySpecialty();
    }
}