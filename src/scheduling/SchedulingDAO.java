
package scheduling;

import jdbc.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class SchedulingDAO {

    // Save a scheduling decision
    public boolean addSchedulingDecision(
            int workloadId,
            int policyId,
            int selectedNodeId,
            String decisionType,
            String decisionReason,
            LocalDateTime scheduledTime) {

        String query = "INSERT INTO SCHEDULING_DECISIONS "
                + "(workload_id, policy_id, selected_node_id, "
                + "decision_type, decision_reason, scheduled_time, "
                + "decision_timestamp) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, workloadId);
            ps.setInt(2, policyId);

            // A value of 0 means no node has been selected.
            if (selectedNodeId > 0) {
                ps.setInt(3, selectedNodeId);
            } else {
                ps.setNull(3, java.sql.Types.INTEGER);
            }

            ps.setString(4, decisionType);
            ps.setString(5, decisionReason);

            if (scheduledTime != null) {
                ps.setTimestamp(6, Timestamp.valueOf(scheduledTime));
            } else {
                ps.setNull(6, java.sql.Types.TIMESTAMP);
            }

            ps.setTimestamp(7, Timestamp.valueOf(LocalDateTime.now()));

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            return rows > 0;

        } catch (SQLException e) {

            System.out.println("Error saving scheduling decision: "
                    + e.getMessage());

            return false;
        }
    }

    // Get all scheduling decisions
    public ArrayList<String> getAllSchedulingDecisions() {

        ArrayList<String> decisions = new ArrayList<>();

        String query = "SELECT * FROM SCHEDULING_DECISIONS "
                + "ORDER BY decision_timestamp DESC";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String decision = "Decision ID: "
                        + rs.getInt("decision_id")
                        + " | Workload ID: "
                        + rs.getInt("workload_id")
                        + " | Policy ID: "
                        + rs.getInt("policy_id")
                        + " | Selected Node ID: "
                        + rs.getInt("selected_node_id")
                        + " | Decision: "
                        + rs.getString("decision_type")
                        + " | Reason: "
                        + rs.getString("decision_reason")
                        + " | Time: "
                        + rs.getTimestamp("decision_timestamp");

                decisions.add(decision);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            System.out.println("Error retrieving scheduling decisions: "
                    + e.getMessage());
        }

        return decisions;
    }

    // Get decisions for a particular workload
    public ArrayList<String> getDecisionsByWorkload(int workloadId) {

        ArrayList<String> decisions = new ArrayList<>();

        String query = "SELECT * FROM SCHEDULING_DECISIONS "
                + "WHERE workload_id = ? "
                + "ORDER BY decision_timestamp DESC";

        try {

            Connection con = DatabaseConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, workloadId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String decision = "Decision ID: "
                        + rs.getInt("decision_id")
                        + " | Workload ID: "
                        + rs.getInt("workload_id")
                        + " | Decision: "
                        + rs.getString("decision_type")
                        + " | Reason: "
                        + rs.getString("decision_reason")
                        + " | Time: "
                        + rs.getTimestamp("decision_timestamp");

                decisions.add(decision);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            System.out.println("Error retrieving workload decisions: "
                    + e.getMessage());
        }

        return decisions;
    }
}
