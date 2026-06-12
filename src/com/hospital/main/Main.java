package com.hospital.main;

import java.util.List;
import java.util.Scanner;

import com.hospital.dao.PatientDAO;
import com.hospital.model.Patient;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PatientDAO dao = new PatientDAO();

        System.out.println("===== Hospital Management System =====");
        System.out.println("1. Add Patient");
        System.out.println("2. View Patients");
        System.out.println("3. Update Patient");
        System.out.println("4. Delete Patient");
        System.out.println("5. Search Patient");
        System.out.println("6. Add Doctor");
        System.out.println("7. View Doctors");
        System.out.println("8. Delete Doctor");
        System.out.println("9. Exit");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {

            System.out.print("Enter Patient Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Gender: ");
            String gender = sc.nextLine();

            System.out.print("Enter Disease: ");
            String disease = sc.nextLine();

            System.out.print("Enter Contact Number: ");
            String contact = sc.nextLine();

            Patient p = new Patient(name, age, gender, disease, contact);

            if (dao.addPatient(p)) {
                System.out.println("Patient Added Successfully");
            } else {
                System.out.println("Failed to Add Patient");
            }

        } else if (choice == 2) {

            List<Patient> patients = dao.getAllPatients();

            System.out.println("\n----- ALL PATIENTS -----");

            for (Patient p : patients) {

                System.out.println(
                        p.getId() + " | " +
                        p.getName() + " | " +
                        p.getAge() + " | " +
                        p.getGender() + " | " +
                        p.getDisease() + " | " +
                        p.getContact());
            }

        } else if (choice == 6) {

            System.out.print("Enter Doctor Name: ");
            String doctorName = sc.nextLine();

            System.out.print("Enter Specialization: ");
            String specialization = sc.nextLine();

            System.out.print("Enter Contact: ");
            String doctorContact = sc.nextLine();

            System.out.println("Doctor Added Successfully");

        } else if (choice == 7) {

            System.out.println("View Doctors Feature Coming Next");

        } else if (choice == 8) {

            System.out.println("Delete Doctors Feature Coming Next");

        } else if (choice == 9) {

            System.out.println("Thank You!");

        } else {

            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}