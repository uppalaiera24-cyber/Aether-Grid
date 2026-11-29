

package execution;

import infrastructure.ComputerNode;
import workload.Workload;
import resource.ResourceAllocator;

public class JobExecutor {

    private ResourceAllocator resourceAllocator;
    private JobExecutionDAO executionDAO;

    private int allocationId;
    private int executionId;

    // Constructor
    public JobExecutor() {

        resourceAllocator = new ResourceAllocator();
        executionDAO = new JobExecutionDAO();

        allocationId = 0;
        executionId = 0;
    }

    // Start workload execution
    public boolean startExecution(
            Workload workload, ComputerNode node) {

        if (workload == null || node == null) {

            System.out.println("Invalid workload or compute node.");
            return false;
        }

        if (allocationId > 0) {

            System.out.println("An allocation is already active.");
            return false;
        }

        // Allocate resources
        int newAllocationId =
                resourceAllocator.allocateResources(node, workload);

        if (newAllocationId <= 0) {

            System.out.println("Workload execution could not start.");
            return false;
        }

        allocationId = newAllocationId;

        // Create execution record in database
        int newExecutionId = executionDAO.startExecution(
                workload.getWorkloadId(),
                node.getNodeId()
        );

        if (newExecutionId <= 0) {

            // Release resources if execution logging fails
            resourceAllocator.releaseResources(
                    node, workload, allocationId
            );

            allocationId = 0;

            System.out.println("Could not create execution record.");
            return false;
        }

        executionId = newExecutionId;

        workload.setWorkloadStatus("RUNNING");

        System.out.println("\n========== JOB EXECUTION ==========");
        System.out.println("Workload: " + workload.getWorkloadName());
        System.out.println("Compute Node: " + node.getNodeName());
        System.out.println("Allocation ID: " + allocationId);
        System.out.println("Execution ID: " + executionId);
        System.out.println("Status: RUNNING");
        System.out.println("===================================");

        return true;
    }

    // Complete workload execution
    public boolean completeExecution(
            Workload workload, ComputerNode node) {

        if (workload == null || node == null
                || allocationId <= 0 || executionId <= 0) {

            System.out.println("No active workload execution found.");
            return false;
        }

        // Release allocated resources
        boolean released = resourceAllocator.releaseResources(
                node, workload, allocationId
        );

        if (!released) {

            System.out.println("Could not release workload resources.");
            return false;
        }

        // Update execution record
        boolean logged = executionDAO.finishExecution(
                executionId, "COMPLETED", null
        );

        workload.setWorkloadStatus("COMPLETED");

        System.out.println("\nWorkload completed successfully.");
        System.out.println("Status: COMPLETED");

        if (!logged) {
            System.out.println("Warning: Execution log was not updated.");
        }

        allocationId = 0;
        executionId = 0;

        return true;
    }

    // Mark workload as failed
    public boolean failExecution(
            Workload workload, ComputerNode node) {

        if (workload == null || node == null
                || allocationId <= 0 || executionId <= 0) {

            System.out.println("No active workload execution found.");
            return false;
        }

        // Release allocated resources
        boolean released = resourceAllocator.releaseResources(
                node, workload, allocationId
        );

        if (!released) {

            System.out.println("Could not release workload resources.");
            return false;
        }

        // Update execution record
        boolean logged = executionDAO.finishExecution(
                executionId,
                "FAILED",
                "Workload execution failed."
        );

        workload.setWorkloadStatus("FAILED");

        System.out.println("\nWorkload execution failed.");
        System.out.println("Status: FAILED");

        if (!logged) {
            System.out.println("Warning: Execution log was not updated.");
        }

        allocationId = 0;
        executionId = 0;

        return true;
    }

    // Get allocation ID
    public int getAllocationId() {
        return allocationId;
    }

    // Get execution ID
    public int getExecutionId() {
        return executionId;
    }
}
