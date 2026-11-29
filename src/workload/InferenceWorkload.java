
package workload;

import java.time.LocalDateTime;

public class InferenceWorkload extends Workload {

    private String modelName;
    private int expectedRequests;

    // Default constructor
    public InferenceWorkload() {
        super();
    }

    // Parameterized constructor
    public InferenceWorkload(int workloadId, int userId,
                             String workloadName, String priority,
                             LocalDateTime submissionTime,
                             LocalDateTime deadline,
                             int estimatedDuration,
                             int requiredCPU, int requiredRAM,
                             int requiredGPU, String workloadStatus,
                             String modelName, int expectedRequests) {

        super(workloadId, userId, workloadName,
              "INFERENCE", priority, submissionTime,
              deadline, estimatedDuration, requiredCPU,
              requiredRAM, requiredGPU, workloadStatus);

        this.modelName = modelName;
        this.expectedRequests = expectedRequests;
    }

    // Getter and Setter for modelName
    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    // Getter and Setter for expectedRequests
    public int getExpectedRequests() {
        return expectedRequests;
    }

    public void setExpectedRequests(int expectedRequests) {
        this.expectedRequests = expectedRequests;
    }

    // Overriding abstract method
    @Override
    public void displayWorkloadDetails() {

        System.out.println("===== INFERENCE WORKLOAD =====");

        System.out.println("Workload ID: " + getWorkloadId());
        System.out.println("Workload Name: " + getWorkloadName());
        System.out.println("Workload Type: INFERENCE");
        System.out.println("Priority: " + getPriority());

        System.out.println("Model Name: " + modelName);
        System.out.println("Expected Requests: " + expectedRequests);

        System.out.println("Required CPU: " + getRequiredCPU());
        System.out.println("Required RAM: " + getRequiredRAM() + " GB");
        System.out.println("Required GPU: " + getRequiredGPU());

        System.out.println("Estimated Duration: "
                + getEstimatedDuration() + " minutes");

        System.out.println("Deadline: " + getDeadline());
        System.out.println("Status: " + getWorkloadStatus());
    }
}
