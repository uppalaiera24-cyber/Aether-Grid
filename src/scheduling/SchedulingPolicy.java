
package scheduling;

import workload.Workload;

public abstract class SchedulingPolicy {

    private int policyId;
    private String policyName;
    private String policyDescription;
    private String policyStatus;

    // Default constructor
    public SchedulingPolicy() {
    }

    // Parameterized constructor
    public SchedulingPolicy(int policyId, String policyName,
            String policyDescription, String policyStatus) {

        this.policyId = policyId;
        this.policyName = policyName;
        this.policyDescription = policyDescription;
        this.policyStatus = policyStatus;
    }

    // Getters and Setters

    public int getPolicyId() {
        return policyId;
    }

    public void setPolicyId(int policyId) {
        this.policyId = policyId;
    }

    public String getPolicyName() {
        return policyName;
    }

    public void setPolicyName(String policyName) {
        this.policyName = policyName;
    }

    public String getPolicyDescription() {
        return policyDescription;
    }

    public void setPolicyDescription(String policyDescription) {
        this.policyDescription = policyDescription;
    }

    public String getPolicyStatus() {
        return policyStatus;
    }

    public void setPolicyStatus(String policyStatus) {
        this.policyStatus = policyStatus;
    }

    // Abstract method for scheduling workloads
    public abstract int compareWorkloads(
            Workload workload1, Workload workload2
    );

    // Display policy details
    public void displayPolicyDetails() {

        System.out.println("\n--- SCHEDULING POLICY ---");

        System.out.println("Policy ID: " + policyId);
        System.out.println("Policy Name: " + policyName);
        System.out.println("Description: " + policyDescription);
        System.out.println("Status: " + policyStatus);
    }
}
