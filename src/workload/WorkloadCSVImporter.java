
package workload;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;

public class WorkloadCSVImporter {

    private WorkloadService workloadService;

    public WorkloadCSVImporter() {
        workloadService = new WorkloadService();
    }

    public void importWorkloads(String filePath) {

        int successful = 0;
        int failed = 0;

        try (BufferedReader br = new BufferedReader(
                new FileReader(filePath))) {

            String line;
            String header = br.readLine(); // Skip CSV header

            while ((line = br.readLine()) != null) {

                    try {
                    if (line.trim().startsWith("userId")) {
                    continue;
                    }

                    String[] data = line.split(",", -1);

                    if (data.length != 10) {
                        throw new IllegalArgumentException(
                                "Invalid number of columns");
                    }

                    int userId = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    String type = data[2].trim();
                    String priority = data[3].trim();

                    LocalDateTime submission =
                            LocalDateTime.parse(data[4].trim());

                    LocalDateTime deadline =
                            LocalDateTime.parse(data[5].trim());

                    int duration = Integer.parseInt(data[6].trim());
                    int cpu = Integer.parseInt(data[7].trim());
                    int ram = Integer.parseInt(data[8].trim());
                    int gpu = Integer.parseInt(data[9].trim());

                    Workload workload;

                    if ("TRAINING".equalsIgnoreCase(type)) {
                        workload = new TrainingWorkload(
                                0, userId, name, priority,
                                submission, deadline, duration,
                                cpu, ram, gpu, "PENDING",
                                "Unknown Model", "Unknown Dataset"
                        );

                    } else if ("INFERENCE".equalsIgnoreCase(type)) {
                        workload = new InferenceWorkload(
                                0, userId, name, priority,
                                submission, deadline, duration,
                                cpu, ram, gpu, "PENDING",
                                "Unknown Model", 0
                        );

                    } else {
                        throw new IllegalArgumentException(
                                "Invalid workload type");
                    }

                    if (workloadService.submitWorkload(workload)) {
                        successful++;
                    } else {
                        failed++;
                    }

                } catch (Exception e) {
                    failed++;
                    System.out.println(
                            "Skipping invalid row: " + line);
                    System.out.println("Reason: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading CSV file: "
                    + e.getMessage());
            return;
        }

        System.out.println("\n========== CSV IMPORT REPORT ==========");
        System.out.println("Successfully Imported: " + successful);
        System.out.println("Failed Imports: " + failed);
    }
}
