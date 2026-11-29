
package analytics;

import workload.Workload;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
public class WorkloadAnalytics {

    // Functional Interface: Predicate
    public void displayWorkloadReport(ArrayList<Workload> workloads) {

        if (workloads == null || workloads.isEmpty()) {
            System.out.println("No workloads available.");
            return;
        }

        // Lambda Expression: filter pending workloads
        Predicate<Workload> isPending =
                w -> "PENDING".equalsIgnoreCase(w.getWorkloadStatus());

        // Stream API: filter workloads
        List<Workload> pendingWorkloads = workloads.stream()
                .filter(isPending)
                .collect(Collectors.toList());

        // Lambda Expression + Stream API: sort by priority
        List<Workload> sortedWorkloads = workloads.stream()
                .sorted((w1, w2) -> {
                    int p1 = getPriorityValue(w1.getPriority());
                    int p2 = getPriorityValue(w2.getPriority());
                    return Integer.compare(p1, p2);
                })
                .collect(Collectors.toList());

        System.out.println("\n========== WORKLOAD ANALYTICS ==========");
        System.out.println("Total Workloads   : " + workloads.size());
        System.out.println("Pending Workloads : " + pendingWorkloads.size());

        System.out.println("\nWorkloads Sorted by Priority:");

        // Lambda Expression: forEach
        sortedWorkloads.forEach(w ->
                System.out.println(
                        w.getWorkloadName() + " | "
                        + w.getPriority() + " | "
                        + w.getWorkloadStatus()
                )
        );

        // Stream API: calculate average duration
        double averageDuration = workloads.stream()
                .mapToInt(Workload::getEstimatedDuration)
                .average()
                .orElse(0.0);

        System.out.printf("\nAverage Estimated Duration: %.2f minutes%n",
                averageDuration);
    }

    private int getPriorityValue(String priority) {
        if ("HIGH".equalsIgnoreCase(priority)) return 1;
        if ("MEDIUM".equalsIgnoreCase(priority)) return 2;
        if ("LOW".equalsIgnoreCase(priority)) return 3;
        return 4;
    }
    
public void exportWorkloadReport(ArrayList<Workload> workloads) {

    if (workloads == null || workloads.isEmpty()) {
        System.out.println("No workloads available to export.");
        return;
    }

    StringBuilder report = new StringBuilder();

    report.append("========== AETHERGRID WORKLOAD REPORT ==========\n");
    report.append("Total Workloads: ").append(workloads.size()).append("\n");

    long pending = workloads.stream()
            .filter(w -> "PENDING".equalsIgnoreCase(w.getWorkloadStatus()))
            .count();

    report.append("Pending Workloads: ").append(pending).append("\n\n");

    report.append("WORKLOAD DETAILS\n");
    report.append("---------------------------------------------\n");

    workloads.forEach(w -> {
        report.append("Name: ").append(w.getWorkloadName()).append("\n");
        report.append("Priority: ").append(w.getPriority()).append("\n");
        report.append("Status: ").append(w.getWorkloadStatus()).append("\n");
        report.append("Duration: ").append(w.getEstimatedDuration())
                .append(" minutes\n\n");
    });

    double averageDuration = workloads.stream()
            .mapToInt(Workload::getEstimatedDuration)
            .average()
            .orElse(0.0);

    report.append("Average Duration: ")
            .append(String.format("%.2f minutes", averageDuration));

    try (BufferedWriter writer = new BufferedWriter(
            new FileWriter("C:\\NetBeansProject\\AetherGrid\\WorkloadReport.txt"))) {

        writer.write(report.toString());

        System.out.println("\nReport exported successfully!");
        System.out.println("File: WorkloadReport.txt");

    } catch (IOException e) {
        System.out.println("Error exporting report: " + e.getMessage());
    }
}

}
