
package workload;

import java.time.LocalDateTime;

public class TrainingWorkload extends Workload {

    private String modelName;
    private String datasetName;

    // Parameterized constructor
    public TrainingWorkload(
            int workloadId,
            int userId,
            String workloadName,
            String priority,
            LocalDateTime submissionTime,
            LocalDateTime deadline,
            int estimatedDuration,
            int requiredCPU,
            int requiredRAM,
            int requiredGPU,
            String workloadStatus,
            String modelName,
            String datasetName) {

        super(
                workloadId,
                userId,
                workloadName,
                "TRAINING",
                priority,
                submissionTime,
                deadline,
                estimatedDuration,
                requiredCPU,
                requiredRAM,
                requiredGPU,
                workloadStatus
        );

        this.modelName = modelName;
        this.datasetName = datasetName;
    }

    // Getters and Setters
    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getDatasetName() {
        return datasetName;
    }

    public void setDatasetName(String datasetName) {
        this.datasetName = datasetName;
    }

    // Display training workload details
    @Override
    public void displayWorkloadDetails() {

        System.out.println("\n--- TRAINING WORKLOAD DETAILS ---");

        System.out.println("Workload ID: " + getWorkloadId());
        System.out.println("User ID: " + getUserId());
        System.out.println("Workload Name: " + getWorkloadName());
        System.out.println("Workload Type: " + getWorkloadType());
        System.out.println("Priority: " + getPriority());
        System.out.println("Submission Time: " + getSubmissionTime());
        System.out.println("Deadline: " + getDeadline());
        System.out.println("Estimated Duration: "
                + getEstimatedDuration() + " minutes");

        System.out.println("Required CPU: " + getRequiredCPU());
        System.out.println("Required RAM: " + getRequiredRAM());
        System.out.println("Required GPU: " + getRequiredGPU());

        System.out.println("Workload Status: " + getWorkloadStatus());

        System.out.println("Model Name: " + modelName);
        System.out.println("Dataset Name: " + datasetName);
    }
}
