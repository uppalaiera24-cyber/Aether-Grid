
package execution;

import jdbc.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class JobExecutionDAO {

    // Insert a new execution record
    public int startExecution(int workloadId, int nodeId) {

        String sql = "INSERT INTO JOB_EXECUTIONS "
                + "(workload_id, node_id, start_time, execution_status) "
                + "VALUES (?, ?, NOW(), 'RUNNING')";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, workloadId);
            ps.setInt(2, nodeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (Exception e) {
            System.out.println(
                    "Error starting execution log: " + e.getMessage()
            );
        }

        return 0;
    }

    // Update execution record when workload completes or fails
    public boolean finishExecution(
            int executionId, String status, String failureReason) {

        String sql = "UPDATE JOB_EXECUTIONS "
                + "SET end_time = NOW(), execution_status = ?, "
                + "failure_reason = ? "
                + "WHERE execution_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, failureReason);
            ps.setInt(3, executionId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println(
                    "Error updating execution log: " + e.getMessage()
            );
        }

        return false;
    }

    // Retrieve all execution logs
    public ArrayList<String> getAllExecutionLogs() {

        ArrayList<String> logs = new ArrayList<>();

        String sql = "SELECT execution_id, workload_id, node_id, "
                + "start_time, end_time, execution_status, failure_reason "
                + "FROM JOB_EXECUTIONS ORDER BY execution_id DESC";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String log =
                        "\nExecution ID: " + rs.getInt("execution_id")
                        + "\nWorkload ID: " + rs.getInt("workload_id")
                        + "\nNode ID: " + rs.getInt("node_id")
                        + "\nStart Time: " + rs.getTimestamp("start_time")
                        + "\nEnd Time: " + rs.getTimestamp("end_time")
                        + "\nStatus: " + rs.getString("execution_status")
                        + "\nFailure Reason: " + rs.getString("failure_reason");

                logs.add(log);
            }

        } catch (Exception e) {
            System.out.println(
                    "Error retrieving execution logs: " + e.getMessage()
            );
        }

        return logs;
    }
}
