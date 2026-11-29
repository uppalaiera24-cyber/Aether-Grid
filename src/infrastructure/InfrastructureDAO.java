
package infrastructure;

import jdbc.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class InfrastructureDAO {

    // Add a Data Centre
    public boolean addDataCentre(DataCentre dc) {

        String query = "INSERT INTO DATA_CENTRES "
                + "(name, location, status) VALUES (?, ?, ?)";

        try {
            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, dc.getName());
            ps.setString(2, dc.getLocation());
            ps.setString(3, dc.getStatus());

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error adding data centre: "
                    + e.getMessage());
            return false;
        }
    }

    // Display all Data Centres
    public ArrayList<DataCentre> getAllDataCentres() {

        ArrayList<DataCentre> centres = new ArrayList<>();

        String query = "SELECT * FROM DATA_CENTRES";

        try {
            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                DataCentre dc = new DataCentre(
                        rs.getInt("data_centre_id"),
                        rs.getString("name"),
                        rs.getString("location"),
                        rs.getString("status")
                );

                centres.add(dc);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error displaying data centres: "
                    + e.getMessage());
        }

        return centres;
    }

    // Add a Cluster
    public boolean addCluster(Cluster cluster) {

        String query = "INSERT INTO CLUSTERS "
                + "(data_centre_id, cluster_name, status) "
                + "VALUES (?, ?, ?)";

        try {
            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, cluster.getDataCentreId());
            ps.setString(2, cluster.getClusterName());
            ps.setString(3, cluster.getStatus());

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error adding cluster: "
                    + e.getMessage());
            return false;
        }
    }

    // Display all Clusters
    public ArrayList<Cluster> getAllClusters() {

        ArrayList<Cluster> clusters = new ArrayList<>();

        String query = "SELECT * FROM CLUSTERS";

        try {
            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Cluster cluster = new Cluster(
                        rs.getInt("cluster_id"),
                        rs.getInt("data_centre_id"),
                        rs.getString("cluster_name"),
                        rs.getString("status")
                );

                clusters.add(cluster);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error displaying clusters: "
                    + e.getMessage());
        }

        return clusters;
    }

    // Add a Compute Node
    public boolean addComputeNode(ComputerNode node) {

        String query = "INSERT INTO COMPUTE_NODES "
                + "(cluster_id, node_name, total_cpu, total_ram, "
                + "total_gpu, available_cpu, available_ram, "
                + "available_gpu, node_status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, node.getClusterId());
            ps.setString(2, node.getNodeName());
            ps.setInt(3, node.getTotalCPU());
            ps.setInt(4, node.getTotalRAM());
            ps.setInt(5, node.getTotalGPU());
            ps.setInt(6, node.getAvailableCPU());
            ps.setInt(7, node.getAvailableRAM());
            ps.setInt(8, node.getAvailableGPU());
            ps.setString(9, node.getNodeStatus());

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error adding compute node: "
                    + e.getMessage());
            return false;
        }
    }

    // Display all Compute Nodes
    public ArrayList<ComputerNode> getAllComputeNodes() {

        ArrayList<ComputerNode> nodes = new ArrayList<>();

        String query = "SELECT * FROM COMPUTE_NODES";

        try {
            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ComputerNode node = new ComputerNode(
                        rs.getInt("node_id"),
                        rs.getInt("cluster_id"),
                        rs.getString("node_name"),
                        rs.getInt("total_cpu"),
                        rs.getInt("total_ram"),
                        rs.getInt("total_gpu"),
                        rs.getInt("available_cpu"),
                        rs.getInt("available_ram"),
                        rs.getInt("available_gpu"),
                        rs.getString("node_status")
                );

                nodes.add(node);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error displaying compute nodes: "
                    + e.getMessage());
        }

        return nodes;
    }
    
public boolean updateNodeStatus(int nodeId, String status) {

    String sql = "UPDATE COMPUTE_NODES SET node_status = ? WHERE node_id = ?";

    try (
        java.sql.Connection con = jdbc.DatabaseConnection.getConnection();
        java.sql.PreparedStatement ps = con.prepareStatement(sql)
    ) {

        ps.setString(1, status);
        ps.setInt(2, nodeId);

        int rows = ps.executeUpdate();

        return rows > 0;

    } catch (java.sql.SQLException e) {
        System.out.println("Database Error: " + e.getMessage());
        return false;
    }
}

}

