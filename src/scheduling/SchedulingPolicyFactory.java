
package scheduling;

public class SchedulingPolicyFactory {

    // Factory method to create scheduling policies
    public static SchedulingPolicy createPolicy(String choice) {

        if (choice == null) {
            return null;
        }

        switch (choice) {

            case "1":
                return new PriorityScheduling();

            case "2":
                return new DeadlineScheduling();

            default:
                return null;
        }
    }
}
