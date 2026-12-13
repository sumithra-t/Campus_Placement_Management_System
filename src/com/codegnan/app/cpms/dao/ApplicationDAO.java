
package com.codegnan.app.cpms.dao;

import java.sql.*;

import com.codegnan.app.cpms.model.Application;

public class ApplicationDAO {

    Connection con;

    public ApplicationDAO(Connection con) {
        this.con = con;
    }

    // Apply for Job
    public void applyForJob(Application a) {

        try {
            // Check Student Average
            String sql = "SELECT AVG(percentage) FROM student_semester_marks WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, a.getStudentId());

            ResultSet rs = ps.executeQuery();

            if (!rs.next() || rs.getObject(1) == null) {
                System.out.println("Student Not Found");
                return;
            }

            double average = rs.getDouble(1);

            // Check Job Eligibility
            String jobSql = "SELECT min_percentage FROM jobs WHERE job_id=?";

            PreparedStatement ps2 = con.prepareStatement(jobSql);

            ps2.setInt(1, a.getJobId());

            ResultSet rs2 = ps2.executeQuery();

            if (!rs2.next()) {
                System.out.println("Job Not Found");
                return;
            }

            double minimum = rs2.getDouble("min_percentage");

            if (average < minimum) {
                System.out.println("You are Not Eligible");
                return;
            }

            // Check Duplicate Application
            String checkSql = "SELECT * FROM job_applications WHERE student_id=? AND job_id=?";

            PreparedStatement ps3 = con.prepareStatement(checkSql);

            ps3.setInt(1, a.getStudentId());
            ps3.setInt(2, a.getJobId());

            ResultSet rs3 = ps3.executeQuery();

            if (rs3.next()) {
                System.out.println("Already Applied for this Job");
                return;
            }

            // Insert Application
            String insertSql = "INSERT INTO job_applications(student_id, job_id, application_status) VALUES(?, ?, ?)";

            PreparedStatement ps4 = con.prepareStatement(insertSql);

            ps4.setInt(1, a.getStudentId());
            ps4.setInt(2, a.getJobId());
            ps4.setString(3, "PENDING");

            int result = ps4.executeUpdate();

            if (result > 0) {
                System.out.println("Application Submitted Successfully!");
                System.out.println("Status: PENDING");
            }

            rs.close();
            ps.close();
            rs2.close();
            ps2.close();
            rs3.close();
            ps3.close();
            ps4.close();

        } catch (Exception e) {
            System.out.println("Application Failed: " + e.getMessage());
        }
    }

    // View All Applications - Admin
    public void viewAllApplications() {

        try {
            String sql =
                    "SELECT a.application_id, a.student_id, s.student_name, " +
                            "j.company_name, j.job_title, a.application_status " +
                            "FROM job_applications a " +
                            "JOIN students s ON a.student_id=s.student_id " +
                            "JOIN jobs j ON a.job_id=j.job_id";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nApplication ID: " +
                        rs.getInt("application_id"));

                System.out.println("Student ID: " +
                        rs.getInt("student_id"));

                System.out.println("Student Name: " +
                        rs.getString("student_name"));

                System.out.println("Company: " +
                        rs.getString("company_name"));

                System.out.println("Job: " +
                        rs.getString("job_title"));

                System.out.println("Status: " +
                        rs.getString("application_status"));
            }

            if (!found) {
                System.out.println("No Applications Found");
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // View My Applications - Student
    public void viewMyApplications(int studentId) {

        try {
            String sql =
                    "SELECT a.application_id, j.company_name, j.job_title, " +
                            "a.application_status FROM job_applications a " +
                            "JOIN jobs j ON a.job_id=j.job_id WHERE a.student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nApplication ID: " +
                        rs.getInt("application_id"));

                System.out.println("Company: " +
                        rs.getString("company_name"));

                System.out.println("Job: " +
                        rs.getString("job_title"));

                System.out.println("Status: " +
                        rs.getString("application_status"));
            }

            if (!found) {
                System.out.println("No Applications Found");
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Update Application Status - Admin
    public void updateApplicationStatus(Application a) {

        try {
            String status = a.getApplicationStatus().toUpperCase();

            if (!status.equals("SELECTED") &&
                    !status.equals("REJECTED")) {

                System.out.println("Invalid Status");
                return;
            }

            String sql =
                    "UPDATE job_applications SET application_status=? " +
                            "WHERE application_id=? AND application_status='PENDING'";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, a.getApplicationId());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Application Status Updated Successfully!");
            } else {
                System.out.println("Application Not Found or Already Decided");
            }

            ps.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // View Reports - Admin
    public void viewReports() {

        try {
            String sql =
                    "SELECT " +
                            "(SELECT COUNT(*) FROM students) AS total_students, " +
                            "(SELECT COUNT(*) FROM jobs) AS total_jobs, " +
                            "(SELECT COUNT(*) FROM job_applications) AS total_applications";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n===== PLACEMENT REPORT =====");

                System.out.println("Total Students: " +
                        rs.getInt("total_students"));

                System.out.println("Total Jobs: " +
                        rs.getInt("total_jobs"));

                System.out.println("Total Applications: " +
                        rs.getInt("total_applications"));
            }

            String statusSql =
                    "SELECT application_status, COUNT(*) AS total " +
                            "FROM job_applications GROUP BY application_status";

            PreparedStatement ps2 = con.prepareStatement(statusSql);

            ResultSet rs2 = ps2.executeQuery();

            int pending = 0;
            int selected = 0;
            int rejected = 0;

            while (rs2.next()) {

                String status = rs2.getString("application_status");
                int count = rs2.getInt("total");

                if (status.equals("PENDING")) {
                    pending = count;
                } else if (status.equals("SELECTED")) {
                    selected = count;
                } else if (status.equals("REJECTED")) {
                    rejected = count;
                }
            }

            System.out.println("Pending Applications: " + pending);
            System.out.println("Selected Applications: " + selected);
            System.out.println("Rejected Applications: " + rejected);

            rs.close();
            ps.close();
            rs2.close();
            ps2.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
