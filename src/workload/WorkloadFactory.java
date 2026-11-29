
package workload;

import java.time.LocalDateTime;

public class WorkloadFactory {

    public static Workload createWorkload(
            String type,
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
            String additionalInfo) {

        if (type == null) {
            throw new IllegalArgumentException(
                    "Workload type cannot be null."
            );
        }

        switch (type.toUpperCase()) {

            case "TRAINING":

                return new TrainingWorkload(
                        workloadId,
                        userId,
                        workloadName,
                        priority,
                        submissionTime,
                        deadline,
                        estimatedDuration,
                        requiredCPU,
                        requiredRAM,
                        requiredGPU,
                        workloadStatus,
                        modelName,
                        additionalInfo
                );

            case "INFERENCE":

                int expectedRequests;

                try {
                    expectedRequests = Integer.parseInt(additionalInfo);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(
                            "Expected requests must be a valid number."
                    );
                }

                return new InferenceWorkload(
                        workloadId,
                        userId,
                        workloadName,
                        priority,
                        submissionTime,
                        deadline,
                        estimatedDuration,
                        requiredCPU,
                        requiredRAM,
                        requiredGPU,
                        workloadStatus,
                        modelName,
                        expectedRequests
                );

            default:

                throw new IllegalArgumentException(
                        "Invalid workload type: " + type
                );
        }
    }
}

