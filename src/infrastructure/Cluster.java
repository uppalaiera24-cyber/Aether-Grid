
package infrastructure;

public class Cluster {

    private int clusterId;
    private int dataCentreId;
    private String clusterName;
    private String status;

    // Default constructor
    public Cluster() {
    }

    // Parameterized constructor
    public Cluster(int clusterId, int dataCentreId,
                   String clusterName, String status) {

        this.clusterId = clusterId;
        this.dataCentreId = dataCentreId;
        this.clusterName = clusterName;
        this.status = status;
    }

    // Getters and Setters

    public int getClusterId() {
        return clusterId;
    }

    public void setClusterId(int clusterId) {
        this.clusterId = clusterId;
    }

    public int getDataCentreId() {
        return dataCentreId;
    }

    public void setDataCentreId(int dataCentreId) {
        this.dataCentreId = dataCentreId;
    }

    public String getClusterName() {
        return clusterName;
    }

    public void setClusterName(String clusterName) {
        this.clusterName = clusterName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Display cluster details
    public void displayDetails() {

        System.out.println("Cluster ID: " + clusterId);
        System.out.println("Data Centre ID: " + dataCentreId);
        System.out.println("Cluster Name: " + clusterName);
        System.out.println("Status: " + status);
    }
}
