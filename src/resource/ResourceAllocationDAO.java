
package resource;

import jdbc.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class ResourceAllocationDAO {

    // Save a new resource allocation
    // Returns the generated Allocation ID
    public int addAllocation(
            int workloadId,
            int nodeId,
            int cpu,
            int ram,
            int gpu) {

        String query = "INSERT INTO RESOURCE_ALLOCATIONS "
                + "(workload_id, node_id, allocated_cpu, allocated_ram, "
                + "allocated_gpu, allocation_status, allocated_at) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    query, Statement.RETURN_GENERATED_KEYS
            );

            ps.setInt(1, workloadId);
            ps.setInt(2, nodeId);
            ps.setInt(3, cpu);
            ps.setInt(4, ram);
            ps.setInt(5, gpu);
            ps.setString(6, "RESERVED");
            ps.setTimestamp(7,
                    Timestamp.valueOf(LocalDateTime.now()));

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            int allocationId = 0;

            if (rs.next()) {
                allocationId = rs.getInt(1);
            }

            rs.close();
            ps.close();
            con.close();

            return allocationId;

        } catch (SQLException e) {

            System.out.println(
                    "Error saving resource allocation: "
                    + e.getMessage()
            );

            return 0;
        }
    }

    // Release an existing allocation
    public boolean releaseAllocation(int allocationId) {

        String query = "UPDATE RESOURCE_ALLOCATIONS "
                + "SET allocation_status = ?, released_at = ? "
                + "WHERE allocation_id = ? "
                + "AND allocation_status = ?";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, "RELEASED");
            ps.setTimestamp(2,
                    Timestamp.valueOf(LocalDateTime.now()));
            ps.setInt(3, allocationId);
            ps.setString(4, "RESERVED");

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            return rows > 0;

        } catch (SQLException e) {

            System.out.println(
                    "Error releasing allocation: "
                    + e.getMessage()
            );

            return false;
        }
    }

    // Retrieve all resource allocations
    public ArrayList<String> getAllAllocations() {

        ArrayList<String> allocations = new ArrayList<>();

        String query = "SELECT * FROM RESOURCE_ALLOCATIONS "
                + "ORDER BY allocated_at DESC";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String allocation =
                        "Allocation ID: "
                        + rs.getInt("allocation_id")
                        + " | Workload ID: "
                        + rs.getInt("workload_id")
                        + " | Node ID: "
                        + rs.getInt("node_id")
                        + " | CPU: "
                        + rs.getInt("allocated_cpu")
                        + " | RAM: "
                        + rs.getInt("allocated_ram")
                        + " | GPU: "
                        + rs.getInt("allocated_gpu")
                        + " | Status: "
                        + rs.getString("allocation_status");

                allocations.add(allocation);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error retrieving allocations: "
                    + e.getMessage()
            );
        }

        return allocations;
    }
}
