package org.example.exercise01;

public class Main {
    public static void main(String[] args) {
        PatientDAO dao = new PatientDAO();

        dao.getAllPatients();
        dao.insertPatient("Nguyen Van A", "2003-05-12", "Sot xuat huyet");
        dao.getAllPatients();

    }
}