package org.example.exercise05.model;

import model.Doctor;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final DoctorService doctorService = new DoctorService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = inputChoice();

            switch (choice) {
                case 1:
                    showDoctors();
                    break;
                case 2:
                    addDoctor();
                    break;
                case 3:
                    statisticBySpecialty();
                    break;
                case 4:
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn từ 1 đến 4.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n========== HỆ THỐNG QUẢN LÝ BÁC SĨ TRỰC CA ==========");
        System.out.println("1. Xem danh sách bác sĩ");
        System.out.println("2. Thêm bác sĩ mới");
        System.out.println("3. Thống kê chuyên khoa");
        System.out.println("4. Thoát chương trình");
        System.out.print("Chọn chức năng: ");
    }

    private static int inputChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void showDoctors() {
        List<Doctor> doctors = doctorService.getAllDoctors();

        if (doctors.isEmpty()) {
            System.out.println("Danh sách bác sĩ đang trống.");
            return;
        }

        System.out.println("\n--- DANH SÁCH BÁC SĨ ---");
        System.out.printf("%-10s %-30s %-20s%n", "Mã số", "Họ tên", "Chuyên khoa");
        System.out.println("-----------------------------------------------------------------");

        for (Doctor doctor : doctors) {
            System.out.println(doctor);
        }
    }

    private static void addDoctor() {
        System.out.println("\n--- THÊM BÁC SĨ MỚI ---");

        System.out.print("Nhập mã bác sĩ: ");
        String doctorId = scanner.nextLine().trim();

        System.out.print("Nhập họ tên bác sĩ: ");
        String fullName = scanner.nextLine().trim();

        System.out.print("Nhập chuyên khoa: ");
        String specialty = scanner.nextLine().trim();

        Doctor doctor = new Doctor(doctorId, fullName, specialty);
        String result = doctorService.addDoctor(doctor);
        System.out.println(result);
    }

    private static void statisticBySpecialty() {
        Map<String, Integer> stats = doctorService.countDoctorsBySpecialty();

        if (stats.isEmpty()) {
            System.out.println("Chưa có dữ liệu để thống kê.");
            return;
        }

        System.out.println("\n--- THỐNG KÊ SỐ LƯỢNG BÁC SĨ THEO CHUYÊN KHOA ---");
        System.out.printf("%-25s %-10s%n", "Chuyên khoa", "Số lượng");
        System.out.println("----------------------------------------");

        for (Map.Entry<String, Integer> entry : stats.entrySet()) {
            System.out.printf("%-25s %-10d%n", entry.getKey(), entry.getValue());
        }
    }
}