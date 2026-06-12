package com.hospital.model;
import com.hospital.dao.PatientDAO;
public class TestPatient {

    public static void main(String[] args) {

        PatientDAO dao = new PatientDAO();

        // INSERT
        Patient p = new Patient();
        p.setName("Rahul");
        p.setAge(25);
        p.setGender("Male");
        p.setDisease("Fever");
        p.setContact("9876543210");

        dao.addPatient(p);
        System.out.println("Inserted");

        // READ
        System.out.println("----- ALL PATIENTS -----");

        for (Patient pt : dao.getAllPatients()) {
            System.out.println(pt.getId() + " " + pt.getName());
        }

        // UPDATE (change ID as per DB)
        Patient u = new Patient();
        u.setId(1);
        u.setName("Rahul Updated");
        u.setAge(26);
        u.setGender("Male");
        u.setDisease("Cold");
        u.setContact("8888888888");

        dao.updatePatient(u);
        System.out.println("Updated");

        // DELETE (change ID as per DB)
        dao.deletePatient(1);
        System.out.println("Deleted");
    }
}