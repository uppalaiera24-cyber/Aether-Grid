
package scheduling;

import workload.Workload;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SchedulingService {

    private SchedulingPolicy schedulingPolicy;

    // Constructor
    public SchedulingService() {
        schedulingPolicy = new PriorityScheduling();
    }

    // Set scheduling policy
    public void setSchedulingPolicy(SchedulingPolicy policy) {

        if (policy != null) {
            schedulingPolicy = policy;
        }
    }

    // Get current scheduling policy
    public SchedulingPolicy getSchedulingPolicy() {
        return schedulingPolicy;
    }

    // Sort workloads using the selected scheduling policy
    public ArrayList<Workload> scheduleWorkloads(
            ArrayList<Workload> workloads) {

        if (workloads == null || workloads.isEmpty()) {
            System.out.println("No workloads available for scheduling.");
            return new ArrayList<>();
        }

        if (schedulingPolicy == null) {
            System.out.println("No scheduling policy selected.");
            return workloads;
        }

        Collections.sort(workloads, new Comparator<Workload>() {

            @Override
            public int compare(Workload w1, Workload w2) {

                return schedulingPolicy.compareWorkloads(w1, w2);
            }
        });

        return workloads;
    }

    // Display scheduled workloads
    public void displayScheduledWorkloads(
            ArrayList<Workload> workloads) {

        if (workloads == null || workloads.isEmpty()) {
            System.out.println("No workloads to display.");
            return;
        }

        System.out.println("\n========== SCHEDULED WORKLOADS ==========");

        for (int i = 0; i < workloads.size(); i++) {

            System.out.println("\nPosition: " + (i + 1));

            workloads.get(i).displayWorkloadDetails();
        }
    }
}
