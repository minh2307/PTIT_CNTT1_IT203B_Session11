package org.example.exercise04;

import org.example.exercise01.PatientDAO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PatientDAO dao = new PatientDAO();

        System.out.println("Nhập mã tra cứu: ");
        //BN00x
        String inputId = sc.nextLine();

        dao.findPatientById(inputId);

    }
}
