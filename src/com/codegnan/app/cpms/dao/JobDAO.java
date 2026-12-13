
package com.codegnan.app.cpms.dao;

import java.sql.*;

import com.codegnan.app.cpms.model.Job;

public class JobDAO {

    Connection con;

    public JobDAO(Connection con) {
        this.con = con;
    }

    // Add Job
    public void addJob(Job j) {

        try {
            String sql = "INSERT INTO jobs(company_name, job_title, min_percentage) VALUES(?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, j.getCompanyName());
            ps.setString(2, j.getJobTitle());
            ps.setDouble(3, j.getMinPercentage());

            int result = ps.executeUpdate();

            if (result > 0) {

                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    System.out.println("Job Added Successfully!");
                    System.out.println("Job ID: " + rs.getInt(1));
                }

                rs.close();
            }

            ps.close();

        } catch (Exception e) {
            System.out.println("Job Addition Failed: " + e.getMessage());
        }
    }

    // View All Jobs
    public void viewAllJobs() {

        try {
            String sql = "SELECT * FROM jobs";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nJob ID: " +
                        rs.getInt("job_id"));

                System.out.println("Company: " +
                        rs.getString("company_name"));

                System.out.println("Job Title: " +
                        rs.getString("job_title"));

                System.out.println("Minimum Percentage: " +
                        rs.getDouble("min_percentage"));
            }

            if (!found) {
                System.out.println("No Jobs Found");
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
