
package scheduling;

import workload.Workload;
import java.time.LocalDateTime;

public class DeadlineScheduling extends SchedulingPolicy {

    // Default constructor
    public DeadlineScheduling() {

        super(
                2,
                "Deadline Based Scheduling",
                "Schedules workloads with the earliest deadline first.",
                "ACTIVE"
        );
    }

    // Compare two workloads based on their deadlines
    @Override
    public int compareWorkloads(
            Workload workload1, Workload workload2) {

        LocalDateTime deadline1 = workload1.getDeadline();

        LocalDateTime deadline2 = workload2.getDeadline();

        return deadline1.compareTo(deadline2);
    }
}
