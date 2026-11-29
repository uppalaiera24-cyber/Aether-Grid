
package infrastructure;

import java.util.ArrayList;

public class InfrastructureService {

    private InfrastructureDAO infrastructureDAO;

    // Constructor
    public InfrastructureService() {
        infrastructureDAO = new InfrastructureDAO();
    }

    // Add a data centre
    public boolean addDataCentre(DataCentre dataCentre) {

        if (dataCentre == null) {
            System.out.println("Data centre information is missing.");
            return false;
        }

        if (dataCentre.getName() == null
                || dataCentre.getName().trim().isEmpty()) {
            System.out.println("Data centre name is required.");
            return false;
        }

        if (dataCentre.getLocation() == null
                || dataCentre.getLocation().trim().isEmpty()) {
            System.out.println("Data centre location is required.");
            return false;
        }

        if (dataCentre.getStatus() == null
                || !dataCentre.getStatus().equalsIgnoreCase("ACTIVE")) {
            System.out.println("New data centre must be ACTIVE.");
            return false;
        }

        return infrastructureDAO.addDataCentre(dataCentre);
    }

    // Retrieve all data centres
    public ArrayList<DataCentre> getAllDataCentres() {
        return infrastructureDAO.getAllDataCentres();
    }

    // Add a cluster
    public boolean addCluster(Cluster cluster) {

        if (cluster == null) {
            System.out.println("Cluster information is missing.");
            return false;
        }

        if (cluster.getDataCentreId() <= 0) {
            System.out.println("Invalid data centre ID.");
            return false;
        }

        if (cluster.getClusterName() == null
                || cluster.getClusterName().trim().isEmpty()) {
            System.out.println("Cluster name is required.");
            return false;
        }

        if (cluster.getStatus() == null
                || !cluster.getStatus().equalsIgnoreCase("ACTIVE")) {
            System.out.println("New cluster must be ACTIVE.");
            return false;
        }

        return infrastructureDAO.addCluster(cluster);
    }

    // Retrieve all clusters
    public ArrayList<Cluster> getAllClusters() {
        return infrastructureDAO.getAllClusters();
    }

    // Add a compute node
    public boolean addComputeNode(ComputerNode node) {

        if (node == null) {
            System.out.println("Compute node information is missing.");
            return false;
        }

        if (node.getClusterId() <= 0) {
            System.out.println("Invalid cluster ID.");
            return false;
        }

        if (node.getNodeName() == null
                || node.getNodeName().trim().isEmpty()) {
            System.out.println("Node name is required.");
            return false;
        }

        if (node.getTotalCPU() <= 0
                || node.getTotalRAM() <= 0
                || node.getTotalGPU() < 0) {
            System.out.println("Invalid total node resources.");
            return false;
        }

        if (node.getAvailableCPU() < 0
                || node.getAvailableRAM() < 0
                || node.getAvailableGPU() < 0
                || node.getAvailableCPU() > node.getTotalCPU()
                || node.getAvailableRAM() > node.getTotalRAM()
                || node.getAvailableGPU() > node.getTotalGPU()) {
            System.out.println("Invalid available resources.");
            return false;
        }

        if (node.getNodeStatus() == null
                || !node.getNodeStatus().equalsIgnoreCase("ACTIVE")) {
            System.out.println("New compute node must be ACTIVE.");
            return false;
        }

        return infrastructureDAO.addComputeNode(node);
    }

    // Retrieve all compute nodes
    public ArrayList<ComputerNode> getAllComputeNodes() {
        return infrastructureDAO.getAllComputeNodes();
    }
    
public boolean updateNodeStatus(int nodeId, String status) {

    if (nodeId <= 0) {
        System.out.println("Invalid Node ID.");
        return false;
    }

    if (status == null ||
        !(status.equals("ACTIVE") ||
          status.equals("INACTIVE") ||
          status.equals("MAINTENANCE"))) {

        System.out.println("Invalid node status.");
        return false;
    }

   return infrastructureDAO.updateNodeStatus(nodeId, status);
}

}
