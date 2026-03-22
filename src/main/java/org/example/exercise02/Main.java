package org.example.exercise02;

public class Main {
    public static void main(String[] args) {
        DrugDAO dao = new DrugDAO();

        dao.createDatabaseAndTable();
        dao.insertDrug("Paracetamol", 21);
        dao.insertDrug("Amoxicillin", 21);
        dao.getAllDrugs();
    }
}
