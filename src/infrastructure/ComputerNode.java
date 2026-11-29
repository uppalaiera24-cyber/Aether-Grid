
package infrastructure;

public class ComputerNode {

    private int nodeId;
    private int clusterId;
    private String nodeName;

    private int totalCPU;
    private int totalRAM;
    private int totalGPU;

    private int availableCPU;
    private int availableRAM;
    private int availableGPU;

    private String nodeStatus;

    // Default constructor
    public ComputerNode() {
    }

    // Parameterized constructor
    public ComputerNode(int nodeId, int clusterId, String nodeName,
                       int totalCPU, int totalRAM, int totalGPU,
                       int availableCPU, int availableRAM,
                       int availableGPU, String nodeStatus) {

        this.nodeId = nodeId;
        this.clusterId = clusterId;
        this.nodeName = nodeName;

        this.totalCPU = totalCPU;
        this.totalRAM = totalRAM;
        this.totalGPU = totalGPU;

        this.availableCPU = availableCPU;
        this.availableRAM = availableRAM;
        this.availableGPU = availableGPU;

        this.nodeStatus = nodeStatus;
    }

    // Getters and Setters

    public int getNodeId() {
        return nodeId;
    }

    public void setNodeId(int nodeId) {
        this.nodeId = nodeId;
    }

    public int getClusterId() {
        return clusterId;
    }

    public void setClusterId(int clusterId) {
        this.clusterId = clusterId;
    }

    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public int getTotalCPU() {
        return totalCPU;
    }

    public void setTotalCPU(int totalCPU) {
        this.totalCPU = totalCPU;
    }

    public int getTotalRAM() {
        return totalRAM;
    }

    public void setTotalRAM(int totalRAM) {
        this.totalRAM = totalRAM;
    }

    public int getTotalGPU() {
        return totalGPU;
    }

    public void setTotalGPU(int totalGPU) {
        this.totalGPU = totalGPU;
    }

    public int getAvailableCPU() {
        return availableCPU;
    }

    public void setAvailableCPU(int availableCPU) {
        this.availableCPU = availableCPU;
    }

    public int getAvailableRAM() {
        return availableRAM;
    }

    public void setAvailableRAM(int availableRAM) {
        this.availableRAM = availableRAM;
    }

    public int getAvailableGPU() {
        return availableGPU;
    }

    public void setAvailableGPU(int availableGPU) {
        this.availableGPU = availableGPU;
    }

    public String getNodeStatus() {
        return nodeStatus;
    }

    public void setNodeStatus(String nodeStatus) {
        this.nodeStatus = nodeStatus;
    }

    // Check whether node has sufficient resources
    public boolean hasSufficientResources(int cpu, int ram, int gpu) {

        return availableCPU >= cpu
                && availableRAM >= ram
                && availableGPU >= gpu
                && nodeStatus.equals("ACTIVE");
    }

    // Display node details
    public void displayDetails() {

        System.out.println("Node ID: " + nodeId);
        System.out.println("Cluster ID: " + clusterId);
        System.out.println("Node Name: " + nodeName);

        System.out.println("Total CPU: " + totalCPU);
        System.out.println("Total RAM: " + totalRAM + " GB");
        System.out.println("Total GPU: " + totalGPU);

        System.out.println("Available CPU: " + availableCPU);
        System.out.println("Available RAM: " + availableRAM + " GB");
        System.out.println("Available GPU: " + availableGPU);

        System.out.println("Node Status: " + nodeStatus);
    }
}
