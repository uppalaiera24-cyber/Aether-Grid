
package workload;

import java.util.ArrayList;

public class WorkloadService {

    private WorkloadDAO workloadDAO;

    // Constructor
    public WorkloadService() {
        workloadDAO = new WorkloadDAO();
    }

    // Submit a new workload
    public boolean submitWorkload(Workload workload) {

        if (workload == null) {
            System.out.println("Workload cannot be empty.");
            return false;
        }

        if (workload.getUserId() <= 0) {
            System.out.println("Invalid user ID.");
            return false;
        }

        if (workload.getWorkloadName() == null
                || workload.getWorkloadName().trim().isEmpty()) {
            System.out.println("Workload name is required.");
            return false;
        }

        if (!"HIGH".equalsIgnoreCase(workload.getPriority())
                && !"MEDIUM".equalsIgnoreCase(workload.getPriority())
                && !"LOW".equalsIgnoreCase(workload.getPriority())) {
            System.out.println("Invalid workload priority.");
            return false;
        }

        if (workload.getSubmissionTime() == null
                || workload.getDeadline() == null) {
            System.out.println("Submission time and deadline are required.");
            return false;
        }

        if (!workload.getDeadline().isAfter(workload.getSubmissionTime())) {
            System.out.println("Deadline must be after submission time.");
            return false;
        }

        if (workload.getEstimatedDuration() <= 0) {
            System.out.println("Estimated duration must be positive.");
            return false;
        }

        if (workload.getRequiredCPU() < 0
                || workload.getRequiredRAM() < 0
                || workload.getRequiredGPU() < 0) {
            System.out.println("Resource requirements cannot be negative.");
            return false;
        }

        if (workload.getRequiredCPU() == 0
                && workload.getRequiredRAM() == 0
                && workload.getRequiredGPU() == 0) {
            System.out.println("At least one resource must be required.");
            return false;
        }

        if (!"TRAINING".equalsIgnoreCase(workload.getWorkloadType())
                && !"INFERENCE".equalsIgnoreCase(workload.getWorkloadType())) {
            System.out.println("Invalid workload type.");
            return false;
        }

        // Every newly submitted workload starts with PENDING status
        workload.setWorkloadStatus("PENDING");

        return workloadDAO.addWorkload(workload);
    }

    // Find workload using ID
    public Workload getWorkload(int workloadId) {

        if (workloadId <= 0) {
            System.out.println("Invalid workload ID.");
            return null;
        }

        return workloadDAO.getWorkloadById(workloadId);
    }

    // Retrieve all workloads
    public ArrayList<Workload> getAllWorkloads() {
        return workloadDAO.getAllWorkloads();
    }

    // Update workload status
    public boolean updateStatus(int workloadId, String status) {

        if (workloadId <= 0) {
            System.out.println("Invalid workload ID.");
            return false;
        }

        if (status == null) {
            System.out.println("Status cannot be empty.");
            return false;
        }

        String[] validStatuses = {
            "PENDING",
            "SCHEDULED",
            "WAITING",
            "RUNNING",
            "COMPLETED",
            "FAILED",
            "REJECTED"
        };

        boolean valid = false;

        for (String validStatus : validStatuses) {
            if (validStatus.equalsIgnoreCase(status)) {
                valid = true;
                break;
            }
        }

        if (!valid) {
            System.out.println("Invalid workload status.");
            return false;
        }

        return workloadDAO.updateWorkloadStatus(
                workloadId, status.toUpperCase()
        );
    }
}
