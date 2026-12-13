
package com.codegnan.app.cpms.dao;

import java.sql.*;
import java.util.*;

import com.codegnan.app.cpms.model.Student;

public class StudentDAO {

    Connection con;

    public StudentDAO(Connection con) {
        this.con = con;
    }

    // Register Student
    public void registerStudent(Student s, int[] marks) {

        try {
            con.setAutoCommit(false);

            String sql = "INSERT INTO students(student_name, department) VALUES(?, ?)";

            PreparedStatement ps = con.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, s.getStudentName());
            ps.setString(2, s.getDepartment());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            rs.next();

            int studentId = rs.getInt(1);

            // Save Semester Marks
            String markSql = "INSERT INTO student_semester_marks(student_id, semester_no, percentage) VALUES(?, ?, ?)";

            PreparedStatement ps2 = con.prepareStatement(markSql);

            int total = 0;

            for (int i = 0; i < 6; i++) {

                ps2.setInt(1, studentId);
                ps2.setInt(2, i + 1);
                ps2.setInt(3, marks[i]);

                ps2.addBatch();

                total += marks[i];
            }

            ps2.executeBatch();

            // Save Skills
            String skillSql = "INSERT INTO student_skills(student_id, skill_name) VALUES(?, ?)";

            PreparedStatement ps3 = con.prepareStatement(skillSql);

            Set<String> skills = new HashSet<>();

            for (String skill : s.getSkills().split(",")) {
                if (!skill.trim().isEmpty()) {
                    skills.add(skill.trim().toUpperCase(Locale.ROOT));
                }
            }

            for (String skill : skills) {
                ps3.setInt(1, studentId);
                ps3.setString(2, skill);
                ps3.addBatch();
            }

            ps3.executeBatch();

            con.commit();

            System.out.println("Student Registered Successfully!");
            System.out.println("Student ID: " + studentId);
            System.out.println("Average: " + total / 6.0);

            rs.close();
            ps.close();
            ps2.close();
            ps3.close();

        } catch (Exception e) {

            try {
                con.rollback();
            } catch (SQLException ex) {
                System.out.println(ex);
            }

            System.out.println("Registration Failed: " + e.getMessage());

        } finally {
            try {
                con.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println(e);
            }
        }
    }

    // View All Students
    public void viewAllStudents() {

        try {
            String sql = "SELECT * FROM students";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nStudent ID: " +
                        rs.getInt("student_id"));

                System.out.println("Name: " +
                        rs.getString("student_name"));

                System.out.println("Department: " +
                        rs.getString("department"));
            }

            if (!found) {
                System.out.println("No Students Found");
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // View Student Profile
    public void viewStudentProfile(int studentId) {

        try {
            String sql = "SELECT * FROM students WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Student ID: " +
                        rs.getInt("student_id"));

                System.out.println("Name: " +
                        rs.getString("student_name"));

                System.out.println("Department: " +
                        rs.getString("department"));

            } else {
                System.out.println("Student Not Found");
                return;
            }

            rs.close();
            ps.close();

            // Display Marks
            String markSql = "SELECT * FROM student_semester_marks WHERE student_id=?";

            PreparedStatement ps2 = con.prepareStatement(markSql);

            ps2.setInt(1, studentId);

            ResultSet rs2 = ps2.executeQuery();

            int total = 0;
            int count = 0;

            while (rs2.next()) {

                int mark = rs2.getInt("percentage");

                System.out.println("Semester " +
                        rs2.getInt("semester_no") + ": " + mark);

                total += mark;
                count++;
            }

            if (count == 6) {
                System.out.println("Average: " + total / 6.0);
            }

            rs2.close();
            ps2.close();

            // Display Skills
            String skillSql = "SELECT * FROM student_skills WHERE student_id=?";

            PreparedStatement ps3 = con.prepareStatement(skillSql);

            ps3.setInt(1, studentId);

            ResultSet rs3 = ps3.executeQuery();

            System.out.print("Skills: ");

            while (rs3.next()) {
                System.out.print(
                        rs3.getString("skill_name") + " "
                );
            }

            System.out.println();

            rs3.close();
            ps3.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
