
package scheduling;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class SchedulingDecisionService {

    private SchedulingDAO schedulingDAO;

    // Constructor
    public SchedulingDecisionService() {
        schedulingDAO = new SchedulingDAO();
    }

    // Save a scheduling decision
    public boolean saveDecision(
            int workloadId,
            int policyId,
            int selectedNodeId,
            String decisionType,
            String decisionReason,
            LocalDateTime scheduledTime) {

        if (workloadId <= 0) {
            System.out.println("Invalid Workload ID.");
            return false;
        }

        if (policyId <= 0) {
            System.out.println("Invalid Scheduling Policy ID.");
            return false;
        }

        if (selectedNodeId < 0) {
            System.out.println("Invalid Compute Node ID.");
            return false;
        }

        if (decisionType == null
                || !(decisionType.equalsIgnoreCase("EXECUTE_NOW")
                || decisionType.equalsIgnoreCase("WAIT")
                || decisionType.equalsIgnoreCase("RESCHEDULE")
                || decisionType.equalsIgnoreCase("REJECT"))) {

            System.out.println("Invalid scheduling decision.");
            return false;
        }

        if (decisionReason == null || decisionReason.trim().isEmpty()) {
            System.out.println("Decision reason is required.");
            return false;
        }

        return schedulingDAO.addSchedulingDecision(
                workloadId,
                policyId,
                selectedNodeId,
                decisionType.toUpperCase(),
                decisionReason,
                scheduledTime
        );
    }

    // Get all scheduling decisions
    public ArrayList<String> getAllDecisions() {
        return schedulingDAO.getAllSchedulingDecisions();
    }

    // Get decisions for a particular workload
    public ArrayList<String> getDecisionsByWorkload(int workloadId) {

        if (workloadId <= 0) {
            System.out.println("Invalid Workload ID.");
            return new ArrayList<>();
        }

        return schedulingDAO.getDecisionsByWorkload(workloadId);
    }

    // Display all decisions
    public void displayAllDecisions() {

        ArrayList<String> decisions = getAllDecisions();

        if (decisions.isEmpty()) {
            System.out.println("No scheduling decisions found.");
            return;
        }

        System.out.println("\n========== SCHEDULING DECISIONS ==========");

        for (String decision : decisions) {
            System.out.println(decision);
        }
    }
}
