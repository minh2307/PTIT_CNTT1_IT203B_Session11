package org.example.exercise03;

public class Main {
    public static void main(String[] args) {
        BedDAO dao = new BedDAO();

        dao.getAll();
        dao.updateBed("1");
        dao.getAll();

    }
}
