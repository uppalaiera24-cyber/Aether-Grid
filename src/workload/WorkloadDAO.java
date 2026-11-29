
package workload;

import jdbc.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class WorkloadDAO {

    // Submit a new workload
    public boolean addWorkload(Workload workload) {

        String query = "INSERT INTO WORKLOADS "
                + "(user_id, workload_name, workload_type, priority, "
                + "submission_time, deadline, estimated_duration, "
                + "required_cpu, required_ram, required_gpu, workload_status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, workload.getUserId());
            ps.setString(2, workload.getWorkloadName());
            ps.setString(3, workload.getWorkloadType());
            ps.setString(4, workload.getPriority());

            ps.setTimestamp(5,
                    Timestamp.valueOf(workload.getSubmissionTime()));

            ps.setTimestamp(6,
                    Timestamp.valueOf(workload.getDeadline()));

            ps.setInt(7, workload.getEstimatedDuration());
            ps.setInt(8, workload.getRequiredCPU());
            ps.setInt(9, workload.getRequiredRAM());
            ps.setInt(10, workload.getRequiredGPU());
            ps.setString(11, workload.getWorkloadStatus());

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error submitting workload: "
                    + e.getMessage());
            return false;
        }
    }

    // Find workload using ID
    public Workload getWorkloadById(int workloadId) {

        String query = "SELECT * FROM WORKLOADS WHERE workload_id = ?";

        try {
            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, workloadId);

            ResultSet rs = ps.executeQuery();

            Workload workload = null;

            if (rs.next()) {

                workload = createWorkloadFromResult(rs);
            }

            rs.close();
            ps.close();
            con.close();

            return workload;

        } catch (SQLException e) {
            System.out.println("Error finding workload: "
                    + e.getMessage());
            return null;
        }
    }

    // Display all workloads
    public ArrayList<Workload> getAllWorkloads() {

        ArrayList<Workload> workloads = new ArrayList<>();

        String query = "SELECT * FROM WORKLOADS";

        try {
            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Workload workload = createWorkloadFromResult(rs);

                if (workload != null) {
                    workloads.add(workload);
                }
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error displaying workloads: "
                    + e.getMessage());
        }

        return workloads;
    }

    // Update workload status
    public boolean updateWorkloadStatus(int workloadId, String status) {

        String query = "UPDATE WORKLOADS "
                + "SET workload_status = ? WHERE workload_id = ?";

        try {
            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, workloadId);

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Error updating workload: "
                    + e.getMessage());
            return false;
        }
    }

    // Convert database record into Java workload object
    private Workload createWorkloadFromResult(ResultSet rs)
            throws SQLException {

        int workloadId = rs.getInt("workload_id");
        int userId = rs.getInt("user_id");
        String name = rs.getString("workload_name");
        String type = rs.getString("workload_type");
        String priority = rs.getString("priority");

        Timestamp submission = rs.getTimestamp("submission_time");
        Timestamp deadline = rs.getTimestamp("deadline");

        int duration = rs.getInt("estimated_duration");
        int cpu = rs.getInt("required_cpu");
        int ram = rs.getInt("required_ram");
        int gpu = rs.getInt("required_gpu");

        String status = rs.getString("workload_status");

        if ("TRAINING".equalsIgnoreCase(type)) {

            return new TrainingWorkload(
                    workloadId,
                    userId,
                    name,
                    priority,
                    submission.toLocalDateTime(),
                    deadline.toLocalDateTime(),
                    duration,
                    cpu,
                    ram,
                    gpu,
                    status,
                    "Unknown Model",
                    "Unknown Dataset"
            );

        } else if ("INFERENCE".equalsIgnoreCase(type)) {

            return new InferenceWorkload(
                    workloadId,
                    userId,
                    name,
                    priority,
                    submission.toLocalDateTime(),
                    deadline.toLocalDateTime(),
                    duration,
                    cpu,
                    ram,
                    gpu,
                    status,
                    "Unknown Model",
                    0
            );
        }

        return null;
    }
}
