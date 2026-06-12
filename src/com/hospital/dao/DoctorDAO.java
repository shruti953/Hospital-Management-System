package com.hospital.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.hospital.db.DBConnection;
import com.hospital.model.Doctor;

public class DoctorDAO {

    public void addDoctor(Doctor doctor) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "INSERT INTO doctors(name,specialization,experience,contact) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, doctor.getName());
            ps.setString(2, doctor.getSpecialization());
            ps.setInt(3, doctor.getExperience());
            ps.setString(4, doctor.getContact());

            ps.executeUpdate();

            System.out.println("Doctor Added Successfully");

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}