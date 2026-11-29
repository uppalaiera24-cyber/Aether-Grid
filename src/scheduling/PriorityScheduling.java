
package scheduling;

import workload.Workload;

public class PriorityScheduling extends SchedulingPolicy {

    // Default constructor
    public PriorityScheduling() {

        super(
                1,
                "Priority Based Scheduling",
                "Schedules high priority workloads first.",
                "ACTIVE"
        );
    }

    // Compare two workloads based on priority
    @Override
    public int compareWorkloads(
            Workload workload1, Workload workload2) {

        int priority1 = getPriorityValue(workload1.getPriority());

        int priority2 = getPriorityValue(workload2.getPriority());

        return Integer.compare(priority1, priority2);
    }

    // Assign numerical values to priorities
    private int getPriorityValue(String priority) {

        if (priority == null) {
            return 4;
        }

        switch (priority.toUpperCase()) {

            case "HIGH":
                return 1;

            case "MEDIUM":
                return 2;

            case "LOW":
                return 3;

            default:
                return 4;
        }
    }
}
