
package com.codegnan.app.cpms.model;

public class Application {

    private int applicationId;
    private int studentId;
    private int jobId;
    private String applicationStatus;

    public Application() {
    }

    public Application(int applicationId, int studentId,
                       int jobId, String applicationStatus) {

        this.applicationId = applicationId;
        this.studentId = studentId;
        this.jobId = jobId;
        this.applicationStatus = applicationStatus;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getJobId() {
        return jobId;
    }

    public void setJobId(int jobId) {
        this.jobId = jobId;
    }

    public String getApplicationStatus() {
        return applicationStatus;
    }

    public void setApplicationStatus(String applicationStatus) {
        this.applicationStatus = applicationStatus;
    }
}
