package com.hospital.test;

import java.util.Scanner;

import com.hospital.dao.PatientDAO;
import com.hospital.model.Patient;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PatientDAO dao = new PatientDAO();

        System.out.println("===== HOSPITAL MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Patient");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        if(choice == 1)
        {
            System.out.print("Enter Name: ");
            String name = sc.next();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            System.out.print("Enter Gender: ");
            String gender = sc.next();

            System.out.print("Enter Disease: ");
            String disease = sc.next();

            System.out.print("Enter Contact: ");
            String contact = sc.next();

            Patient p = new Patient();

            p.setName(name);
            p.setAge(age);
            p.setGender(gender);
            p.setDisease(disease);
            p.setContact(contact);

            boolean status = dao.addPatient(p);

            if(status)
            {
                System.out.println("Patient Added Successfully");
            }
            else
            {
                System.out.println("Failed to Add Patient");
            }
        }

        sc.close();
    }
}