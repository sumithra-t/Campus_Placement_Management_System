
package com.codegnan.app.cpms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

import com.codegnan.app.cpms.model.Student;
import com.codegnan.app.cpms.model.Job;
import com.codegnan.app.cpms.model.Application;

import com.codegnan.app.cpms.dao.StudentDAO;
import com.codegnan.app.cpms.dao.JobDAO;
import com.codegnan.app.cpms.dao.ApplicationDAO;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            // Database Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/campus",
                    "root",
                    "Sumithra@123"
            );

            // DAO Objects
            StudentDAO studentDAO = new StudentDAO(con);
            JobDAO jobDAO = new JobDAO(con);
            ApplicationDAO applicationDAO = new ApplicationDAO(con);

            int choice;

            do {
                System.out.println("\n===== CAMPUS PLACEMENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Register Student");
                System.out.println("2. Admin Menu");
                System.out.println("3. Student Menu");
                System.out.println("0. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        int[] marks = new int[6];

                        for (int i = 0; i < 6; i++) {
                            System.out.print("Enter Semester " + (i + 1) + " Marks: ");
                            marks[i] = sc.nextInt();
                        }

                        sc.nextLine();

                        System.out.print("Enter Skills (Java, SQL): ");
                        String skills = sc.nextLine();

                        Student s = new Student();
                        s.setStudentName(name);
                        s.setDepartment(department);
                        s.setSkills(skills);

                        studentDAO.registerStudent(s, marks);

                        break;

                    case 2:

                        int adminChoice;

                        do {
                            System.out.println("\n===== ADMIN MENU =====");
                            System.out.println("1. View All Students");
                            System.out.println("2. Add Job");
                            System.out.println("3. View All Jobs");
                            System.out.println("4. View All Applications");
                            System.out.println("5. Update Application Status");
                            System.out.println("6. View Reports");
                            System.out.println("0. Back");

                            System.out.print("Enter Choice: ");
                            adminChoice = sc.nextInt();

                            switch (adminChoice) {

                                case 1:
                                    studentDAO.viewAllStudents();
                                    break;

                                case 2:

                                    sc.nextLine();

                                    System.out.print("Enter Company Name: ");
                                    String company = sc.nextLine();

                                    System.out.print("Enter Job Title: ");
                                    String title = sc.nextLine();

                                    System.out.print("Enter Minimum Percentage: ");
                                    double percentage = sc.nextDouble();

                                    Job j = new Job();
                                    j.setCompanyName(company);
                                    j.setJobTitle(title);
                                    j.setMinPercentage(percentage);

                                    jobDAO.addJob(j);

                                    break;

                                case 3:
                                    jobDAO.viewAllJobs();
                                    break;

                                case 4:
                                    applicationDAO.viewAllApplications();
                                    break;

                                case 5:

                                    System.out.print("Enter Application ID: ");
                                    int appId = sc.nextInt();

                                    sc.nextLine();

                                    System.out.print("Enter Status (SELECTED / REJECTED): ");
                                    String status = sc.nextLine();

                                    Application a = new Application();
                                    a.setApplicationId(appId);
                                    a.setApplicationStatus(status);

                                    applicationDAO.updateApplicationStatus(a);

                                    break;

                                case 6:
                                    applicationDAO.viewReports();
                                    break;

                                case 0:
                                    System.out.println("Back to Main Menu");
                                    break;

                                default:
                                    System.out.println("Invalid Choice");
                            }

                        } while (adminChoice != 0);

                        break;

                    case 3:

                        System.out.print("Enter Student ID: ");
                        int studentId = sc.nextInt();

                        int studentChoice;

                        do {
                            System.out.println("\n===== STUDENT MENU =====");
                            System.out.println("1. View My Profile");
                            System.out.println("2. View Jobs");
                            System.out.println("3. Apply for Job");
                            System.out.println("4. View My Applications");
                            System.out.println("0. Back");

                            System.out.print("Enter Choice: ");
                            studentChoice = sc.nextInt();

                            switch (studentChoice) {

                                case 1:
                                    studentDAO.viewStudentProfile(studentId);
                                    break;

                                case 2:
                                    jobDAO.viewAllJobs();
                                    break;

                                case 3:

                                    System.out.print("Enter Job ID: ");
                                    int jobId = sc.nextInt();

                                    Application app = new Application();
                                    app.setStudentId(studentId);
                                    app.setJobId(jobId);

                                    applicationDAO.applyForJob(app);

                                    break;

                                case 4:
                                    applicationDAO.viewMyApplications(studentId);
                                    break;

                                case 0:
                                    System.out.println("Back to Main Menu");
                                    break;

                                default:
                                    System.out.println("Invalid Choice");
                            }

                        } while (studentChoice != 0);

                        break;

                    case 0:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 0);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
