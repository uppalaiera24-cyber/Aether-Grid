
package resource;

import infrastructure.ComputerNode;
import workload.Workload;

public class ResourceAllocator {

    private ResourceAllocationDAO allocationDAO;

    // Constructor
    public ResourceAllocator() {
        allocationDAO = new ResourceAllocationDAO();
    }

    // Check whether sufficient resources are available
    public boolean checkResourceAvailability(
            ComputerNode node, Workload workload) {

        if (node == null || workload == null) {
            return false;
        }

        return node.hasSufficientResources(
                workload.getRequiredCPU(),
                workload.getRequiredRAM(),
                workload.getRequiredGPU()
        );
    }

    // Allocate resources and return Allocation ID
   
public int allocateResources(
        ComputerNode node, Workload workload) {

    if (node == null || workload == null) {
        return 0;
    }

    synchronized (node) {

        if (!checkResourceAvailability(node, workload)) {
            System.out.println("Insufficient resources available.");
            return 0;
        }

        int allocationId = allocationDAO.addAllocation(
                workload.getWorkloadId(),
                node.getNodeId(),
                workload.getRequiredCPU(),
                workload.getRequiredRAM(),
                workload.getRequiredGPU()
        );

        if (allocationId <= 0) {
            System.out.println("Could not save resource allocation.");
            return 0;
        }

        node.setAvailableCPU(
                node.getAvailableCPU() - workload.getRequiredCPU());

        node.setAvailableRAM(
                node.getAvailableRAM() - workload.getRequiredRAM());

        node.setAvailableGPU(
                node.getAvailableGPU() - workload.getRequiredGPU());

        System.out.println("Resources allocated successfully.");
        System.out.println("Allocation ID: " + allocationId);

        return allocationId;
    }
}

public boolean releaseResources(
        ComputerNode node,
        Workload workload,
        int allocationId) {

    if (node == null || workload == null || allocationId <= 0) {
        return false;
    }

    synchronized (node) {

        boolean released =
                allocationDAO.releaseAllocation(allocationId);

        if (!released) {
            System.out.println("Could not release database allocation.");
            return false;
        }

        node.setAvailableCPU(
                node.getAvailableCPU() + workload.getRequiredCPU());

        node.setAvailableRAM(
                node.getAvailableRAM() + workload.getRequiredRAM());

        node.setAvailableGPU(
                node.getAvailableGPU() + workload.getRequiredGPU());

        System.out.println("Resources released successfully.");

        return true;
    }
}

}
