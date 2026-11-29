
package workload;

import java.time.LocalDateTime;

public abstract class Workload {

    private int workloadId;
    private int userId;
    private String workloadName;
    private String workloadType;

    private String priority;
    private LocalDateTime submissionTime;
    private LocalDateTime deadline;

    private int estimatedDuration;

    private int requiredCPU;
    private int requiredRAM;
    private int requiredGPU;

    private String workloadStatus;

    // Default constructor
    public Workload() {
    }

    // Parameterized constructor
    public Workload(int workloadId, int userId,
                    String workloadName, String workloadType,
                    String priority, LocalDateTime submissionTime,
                    LocalDateTime deadline, int estimatedDuration,
                    int requiredCPU, int requiredRAM,
                    int requiredGPU, String workloadStatus) {

        this.workloadId = workloadId;
        this.userId = userId;
        this.workloadName = workloadName;
        this.workloadType = workloadType;
        this.priority = priority;
        this.submissionTime = submissionTime;
        this.deadline = deadline;
        this.estimatedDuration = estimatedDuration;
        this.requiredCPU = requiredCPU;
        this.requiredRAM = requiredRAM;
        this.requiredGPU = requiredGPU;
        this.workloadStatus = workloadStatus;
    }

    // Getters and Setters

    public int getWorkloadId() {
        return workloadId;
    }

    public void setWorkloadId(int workloadId) {
        this.workloadId = workloadId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getWorkloadName() {
        return workloadName;
    }

    public void setWorkloadName(String workloadName) {
        this.workloadName = workloadName;
    }

    public String getWorkloadType() {
        return workloadType;
    }

    public void setWorkloadType(String workloadType) {
        this.workloadType = workloadType;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public LocalDateTime getSubmissionTime() {
        return submissionTime;
    }

    public void setSubmissionTime(LocalDateTime submissionTime) {
        this.submissionTime = submissionTime;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public int getEstimatedDuration() {
        return estimatedDuration;
    }

    public void setEstimatedDuration(int estimatedDuration) {
        this.estimatedDuration = estimatedDuration;
    }

    public int getRequiredCPU() {
        return requiredCPU;
    }

    public void setRequiredCPU(int requiredCPU) {
        this.requiredCPU = requiredCPU;
    }

    public int getRequiredRAM() {
        return requiredRAM;
    }

    public void setRequiredRAM(int requiredRAM) {
        this.requiredRAM = requiredRAM;
    }

    public int getRequiredGPU() {
        return requiredGPU;
    }

    public void setRequiredGPU(int requiredGPU) {
        this.requiredGPU = requiredGPU;
    }

    public String getWorkloadStatus() {
        return workloadStatus;
    }

    public void setWorkloadStatus(String workloadStatus) {
        this.workloadStatus = workloadStatus;
    }

    // Abstract method
    public abstract void displayWorkloadDetails();
}
