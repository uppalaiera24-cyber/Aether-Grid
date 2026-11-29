
package agent;

import workload.Workload;
import energy.GridCondition;
import java.time.LocalDateTime;

public class WorkloadAgent {

    // Decide what should happen to a workload
    public String makeDecision(
            Workload workload, GridCondition condition) {

        if (workload == null || condition == null) {
            return "REJECT";
        }

        LocalDateTime currentTime = LocalDateTime.now();

        // Check whether workload deadline has passed
        if (workload.getDeadline().isBefore(currentTime)) {
            return "REJECT";
        }

        // Check whether workload deadline is very close
        boolean urgent = workload.getDeadline()
                .isBefore(currentTime.plusHours(2));

        // High priority workloads should execute immediately
        if ("HIGH".equalsIgnoreCase(workload.getPriority())) {
            return "EXECUTE_NOW";
        }

        // Urgent workloads should not be delayed
        if (urgent) {
            return "EXECUTE_NOW";
        }

        // Check electricity price
        boolean expensiveElectricity =
                condition.getElectricityPrice() > 10.0;

        // Check carbon intensity
        boolean highCarbon =
                condition.getCarbonIntensity() > 500.0;

        // Check renewable energy availability
        boolean lowRenewableEnergy =
                condition.getRenewablePercentage() < 30.0;

        // If electricity is expensive or carbon intensity is high
        if (expensiveElectricity || highCarbon) {

            // If renewable energy is also low, reschedule
            if (lowRenewableEnergy) {
                return "RESCHEDULE";
            }

            return "WAIT";
        }

        // Conditions are suitable for workload execution
        return "EXECUTE_NOW";
    }

    // Explain the decision
    public String getDecisionReason(
            Workload workload, GridCondition condition) {

        String decision = makeDecision(workload, condition);

        switch (decision) {

            case "EXECUTE_NOW":
                return "Workload can execute under current conditions.";

            case "WAIT":
                return "Waiting for better electricity or carbon conditions.";

            case "RESCHEDULE":
                return "Workload should be moved to a more suitable time.";

            case "REJECT":
                return "Workload deadline has expired or required data is missing.";

            default:
                return "Unable to determine scheduling decision.";
        }
    }
}
