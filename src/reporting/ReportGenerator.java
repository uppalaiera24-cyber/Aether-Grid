
package reporting;

import jdbc.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReportGenerator {

    public void generateSystemSummary() {

        String sql = "SELECT "
                + "(SELECT COUNT(*) FROM USERS) AS total_users, "
                + "(SELECT COUNT(*) FROM DATA_CENTRES) AS total_data_centres, "
                + "(SELECT COUNT(*) FROM CLUSTERS) AS total_clusters, "
                + "(SELECT COUNT(*) FROM COMPUTE_NODES) AS total_nodes, "
                + "(SELECT COUNT(*) FROM WORKLOADS) AS total_workloads, "
                + "(SELECT COUNT(*) FROM WORKLOADS WHERE workload_status='PENDING') AS pending_workloads, "
                + "(SELECT COUNT(*) FROM WORKLOADS WHERE workload_status='RUNNING') AS running_workloads, "
                + "(SELECT COUNT(*) FROM WORKLOADS WHERE workload_status='COMPLETED') AS completed_workloads, "
                + "(SELECT COUNT(*) FROM WORKLOADS WHERE workload_status='FAILED') AS failed_workloads, "
                + "(SELECT COUNT(*) FROM SCHEDULING_DECISIONS) AS total_decisions, "
                + "(SELECT COUNT(*) FROM JOB_EXECUTIONS) AS total_executions, "
                + "(SELECT COUNT(*) FROM ENERGY_RECORDS) AS total_energy_records";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("\n========== AETHERGRID SYSTEM SUMMARY ==========");

                System.out.println("\n--- Infrastructure ---");
                System.out.println("Total Users       : " + rs.getInt("total_users"));
                System.out.println("Data Centres      : " + rs.getInt("total_data_centres"));
                System.out.println("Clusters          : " + rs.getInt("total_clusters"));
                System.out.println("Compute Nodes     : " + rs.getInt("total_nodes"));

                System.out.println("\n--- Workload Statistics ---");
                System.out.println("Total Workloads   : " + rs.getInt("total_workloads"));
                System.out.println("Pending Workloads : " + rs.getInt("pending_workloads"));
                System.out.println("Running Workloads : " + rs.getInt("running_workloads"));
                System.out.println("Completed Workloads: " + rs.getInt("completed_workloads"));
                System.out.println("Failed Workloads  : " + rs.getInt("failed_workloads"));

                System.out.println("\n--- Execution & Sustainability ---");
                System.out.println("Scheduling Decisions: " + rs.getInt("total_decisions"));
                System.out.println("Job Executions      : " + rs.getInt("total_executions"));
                System.out.println("Energy Records      : " + rs.getInt("total_energy_records"));

                System.out.println("\n================================================");
            }

        } catch (SQLException e) {
            System.out.println("Error generating system summary: " + e.getMessage());
        }
    }
}
