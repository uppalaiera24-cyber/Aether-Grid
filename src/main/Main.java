package main;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

import jdbc.DatabaseConnection;
import workload.Workload;
import workload.WorkloadFactory;
import workload.WorkloadService;
import agent.WorkloadAgent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import energy.EnergyService;
import energy.GridCondition;
import infrastructure.DataCentre;
import infrastructure.Cluster;
import infrastructure.ComputerNode;
import infrastructure.InfrastructureService;
import workload.Workload;
import workload.WorkloadService;
import scheduling.SchedulingService;
import scheduling.SchedulingDecisionService;
import scheduling.PriorityScheduling;
import scheduling.DeadlineScheduling;
import execution.JobExecutor;
import execution.JobExecutionDAO;
// For Module 4
import energy.EnergyService;
import energy.GridCondition;

import java.time.LocalDateTime;
import java.util.ArrayList;
// For Module 5
import analytics.EnergyAnalytics;
import analytics.CarbonAnalytics;
import reporting.ReportGenerator;

// Module 6
import user.User;
import user.UserService;
import workload.*;
import user.AuthenticationService;
import user.UserSession;
import user.User;
import scheduling.*;
import analytics.WorkloadAnalytics;
public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static boolean running = true;
    private static SchedulingService schedulingService
            = new SchedulingService();
    private static UserService userService = new UserService();
    private static int currentUserId = 1;
    private static String activePolicyName = "Not Configured";
    private static AuthenticationService authService
            = new AuthenticationService();
    private static String selectedRole = "";
    // ROLE SELECTION

    public static void selectRole() {

        System.out.println("\n========== AETHERGRID ==========");
        System.out.println("Select Your Role:");
        System.out.println("1. Admin");
        System.out.println("2. Workload Submitter");
        System.out.println("3. Operations Engineer");

        while (true) {

            System.out.print("\nEnter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    selectedRole = "Admin";
                    break;

                case "2":
                    selectedRole = "Workload Submitter";
                    break;

                case "3":
                    selectedRole = "Operations Engineer";
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1, 2 or 3.");
                    continue;
            }

            break;
        }

        System.out.println("\nRole selected: " + selectedRole);
    }

    public static void main(String[] args) {

        System.out.println("\nConnecting to AetherGrid Database...");

        try {
            Connection con = DatabaseConnection.getConnection();
            System.out.println("Database connected successfully!");
            con.close();

        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            System.out.println(e.getMessage());
            return;
        }

        selectRole();

        while (running) {
            showMainMenu();
        }

        System.out.println("\nAetherGrid session terminated.");
        sc.close();

    }

    // MAIN MENU
    public static void showMainMenu() {

        System.out.println("\n");
        System.out.println("================================================================================");
        System.out.println("                           AETHERGRID CONSOLE v1.0");
        System.out.println("    Carbon-Aware AI Workload & Infrastructure Management System");
        System.out.println("================================================================================");
        System.out.println(" Selected Role: " + selectedRole + " | Database: Connected");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println(" [1] Workload Management");
        System.out.println(" [2] Infrastructure & Compute Topology");
        System.out.println(" [3] Dispatch & Execution Engine");
        System.out.println(" [4] Energy & Grid Telemetry");
        System.out.println(" [5] Analytics & Sustainability Reports");
        System.out.println(" [6] Account & Session Settings");
        System.out.println(" [0] Exit System");
        System.out.println("--------------------------------------------------------------------------------");

        System.out.print(" Select an option (0-6): ");

        String choice = sc.nextLine();

        switch (choice) {

            case "1":
                workloadMenu();
                break;

            case "2":
                infrastructureMenu();
                break;

            case "3":
                dispatchMenu();
                break;

            case "4":
                energyMenu();
                break;

            case "5":
                analyticsMenu();
                break;

            case "6":
                accountSettingsMenu(currentUserId);
                break;

            case "0":
                running = false;
                break;

            default:
                System.out.println("Invalid option. Please try again.");
        }
    }

    // 1. WORKLOAD MANAGEMENT
    public static void workloadMenu() {

        boolean back = false;

        while (!back && running) {

            System.out.println("\n========== WORKLOAD MANAGEMENT ==========");
            System.out.println(" [1] Submit New Workload");
            System.out.println(" [2] View All Active Workloads");
            System.out.println(" [3] View Workload History");
            System.out.println(" [4] Inspect Workload Details");
            System.out.println(" [5] Cancel / Abort Workload");
            System.out.println(" [6] Import Workloads from CSV");
            System.out.println(" [9] Return to Main Menu");
            System.out.println(" [0] Exit System");

            System.out.print(" Select an option: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    submitNewWorkload();
                    break;

                case "2":
                    viewActiveWorkloads();
                    break;

                case "3":
                    viewWorkloadHistory();
                    break;

                case "5":
                    cancelWorkload();
                    break;
                case "6":
                    importWorkloadsFromCSV();
                    break;
                case "9":
                    back = true;
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

// SUBMIT NEW WORKLOAD
    public static void submitNewWorkload() {

        try {

            System.out.println("\n========== NEW WORKLOAD SUBMISSION ==========");

            // 1. Enter User ID
            System.out.print("Enter User ID: ");
            int userId = Integer.parseInt(sc.nextLine());

            // 2. Enter workload name
            System.out.print("Enter Workload Name: ");
            String workloadName = sc.nextLine();

            // 3. Select workload type
            System.out.println("\nSelect Workload Type:");
            System.out.println("1. Training");
            System.out.println("2. Inference");

            System.out.print("Enter choice: ");
            String typeChoice = sc.nextLine();

            String workloadType;

            if (typeChoice.equals("1")) {
                workloadType = "TRAINING";
            } else if (typeChoice.equals("2")) {
                workloadType = "INFERENCE";
            } else {
                System.out.println("Invalid workload type.");
                return;
            }

            // 4. Enter priority
            System.out.println("\nSelect Priority:");
            System.out.println("1. HIGH");
            System.out.println("2. MEDIUM");
            System.out.println("3. LOW");

            System.out.print("Enter choice: ");
            String priorityChoice = sc.nextLine();

            String priority;

            switch (priorityChoice) {
                case "1":
                    priority = "HIGH";
                    break;

                case "2":
                    priority = "MEDIUM";
                    break;

                case "3":
                    priority = "LOW";
                    break;

                default:
                    System.out.println("Invalid priority.");
                    return;
            }

            // 5. Enter compute requirements
            System.out.print("\nEnter Required CPU: ");
            int cpu = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Required RAM (GB): ");
            int ram = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Required GPU: ");
            int gpu = Integer.parseInt(sc.nextLine());

            // 6. Enter estimated duration
            System.out.print("Enter Estimated Duration (minutes): ");
            int duration = Integer.parseInt(sc.nextLine());

            // 7. Enter deadline
            System.out.println(
                    "\nEnter Deadline (yyyy-MM-dd HH:mm)"
            );

            System.out.print("Deadline: ");
            String deadlineInput = sc.nextLine();

            DateTimeFormatter formatter
                    = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

            LocalDateTime submissionTime = LocalDateTime.now();

            LocalDateTime deadline
                    = LocalDateTime.parse(deadlineInput, formatter);

            // 8. Enter model information
            System.out.print("\nEnter Model Name: ");
            String modelName = sc.nextLine();

            String additionalInfo;

            if (workloadType.equals("TRAINING")) {

                System.out.print("Enter Dataset Name: ");
                additionalInfo = sc.nextLine();

            } else {

                System.out.print("Enter Expected Number of Requests: ");
                additionalInfo = sc.nextLine();

                // Validate expected requests
                int requests = Integer.parseInt(additionalInfo);

                if (requests <= 0) {
                    System.out.println(
                            "Expected requests must be greater than zero."
                    );
                    return;
                }
            }

            // 9. Create workload using Factory Pattern
            Workload workload = WorkloadFactory.createWorkload(
                    workloadType,
                    0,
                    userId,
                    workloadName,
                    priority,
                    submissionTime,
                    deadline,
                    duration,
                    cpu,
                    ram,
                    gpu,
                    "PENDING",
                    modelName,
                    additionalInfo
            );

            // 10. Submit workload through Service Layer
            WorkloadService workloadService
                    = new WorkloadService();

            System.out.println("\nSubmitting workload...");

            boolean success
                    = workloadService.submitWorkload(workload);

            if (success) {

                System.out.println(
                        "\n========================================"
                );

                System.out.println(
                        "WORKLOAD SUBMITTED SUCCESSFULLY!"
                );

                System.out.println(
                        "Workload Name: " + workloadName
                );

                System.out.println(
                        "Workload Type: " + workloadType
                );

                System.out.println(
                        "Priority: " + priority
                );

                System.out.println(
                        "Status: PENDING"
                );

                System.out.println(
                        "========================================"
                );

            } else {

                System.out.println(
                        "\nWorkload submission failed."
                );

                System.out.println(
                        "Please check the entered details."
                );
            }

        } catch (NumberFormatException e) {

            System.out.println(
                    "Invalid number entered. Please enter numeric values."
            );

        } catch (java.time.format.DateTimeParseException e) {

            System.out.println(
                    "Invalid date format. Use yyyy-MM-dd HH:mm."
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "Invalid workload details: " + e.getMessage()
            );

        } catch (Exception e) {

            System.out.println(
                    "Error submitting workload: " + e.getMessage()
            );
        }
    }

    // 2. INFRASTRUCTURE MANAGEMENT
    public static void infrastructureMenu() {

        boolean back = false;

        while (!back && running) {

            System.out.println("\n========== INFRASTRUCTURE & COMPUTE TOPOLOGY ==========");
            System.out.println(" [1] Infrastructure Topology Overview");
            System.out.println(" [2] Register Data Centre");
            System.out.println(" [3] Register Cluster");
            System.out.println(" [4] Register Compute Node");
            System.out.println(" [5] Node Maintenance Mode");
            System.out.println(" [9] Return to Main Menu");
            System.out.println(" [0] Exit System");

            System.out.print(" Select an option: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    viewInfrastructureTopology();
                    break;

                case "2":
                    registerDataCentre();
                    break;

                case "3":
                    registerCluster();
                    break;

                case "4":
                    registerComputeNode();
                    break;

                case "5":
                    manageNodeMaintenance();
                    break;

                case "9":
                    back = true;
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // 3. DISPATCH & EXECUTION
    public static void dispatchMenu() {

        boolean back = false;

        while (!back && running) {

            System.out.println("\n========== DISPATCH & EXECUTION ENGINE ==========");
            System.out.println(" [1] Inspect Pending Queue");
            System.out.println(" [2] Configure Active Policy");
            System.out.println(" [3] Run Dispatch Cycle");
            System.out.println(" [4] Inspect Execution Logs");
            System.out.println(" [9] Return to Main Menu");
            System.out.println(" [0] Exit System");

            System.out.print(" Select an option: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    viewPendingWorkloadQueue();
                    break;

                case "2":
                    configureSchedulingPolicy();
                    break;
                case "3":
                    runDispatchCycle();
                    break;

                case "4":
                    inspectExecutionLogs();
                    break;

                case "9":
                    back = true;
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // 4. ENERGY & GRID TELEMETRY
    public static void energyMenu() {

        boolean back = false;

        while (!back && running) {

            System.out.println("\n========== ENERGY & GRID TELEMETRY ==========");
            System.out.println(" [1] Current Grid Conditions");
            System.out.println(" [2] Refresh / Poll Grid Data");
            System.out.println(" [3] Grid History by Region");
            System.out.println(" [9] Return to Main Menu");
            System.out.println(" [0] Exit System");

            System.out.print(" Select an option: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    viewCurrentGridConditions();
                    break;

                case "2":
                    refreshGridTelemetry();
                    break;

                case "3":
                    viewGridConditionHistory();
                    break;

                case "9":
                    back = true;
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // 5. ANALYTICS & REPORTS
    public static void analyticsMenu() {

        boolean back = false;

        while (!back && running) {

            System.out.println("\n========== ANALYTICS & SUSTAINABILITY REPORTS ==========");
            System.out.println(" [1] Aggregate Energy Consumption");
            System.out.println(" [2] Carbon Abatement Analytics");
            System.out.println(" [3] Generate System Summary Report");
            System.out.println(" [4] Workload Analytics");
            System.out.println(" [9] Return to Main Menu");
            System.out.println(" [0] Exit System");

            System.out.print(" Select an option: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    viewEnergyAnalytics();
                    break;

                case "2":
                    viewCarbonAnalytics();
                    break;

                case "3":
                    generateSystemReport();
                    break;
                case "4":
                    displayWorkloadAnalytics();
                    break;
                case "9":
                    back = true;
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // 6. ACCOUNT & SESSION SETTINGS
    public static void accountSettingsMenu(int userId) {

        boolean back = false;

        while (!back) {

            System.out.println("\n========== ACCOUNT & SESSION SETTINGS ==========");
            System.out.println("1. View My Profile");
            System.out.println("2. Update Profile");
            System.out.println("3. Change Password");
            System.out.println("4. View Account Status");
            System.out.println("9. Back to Main Menu");
            System.out.println("0. Exit Application");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    viewMyProfile(userId);
                    break;

                case "2":
                    updateMyProfile(userId);
                    break;

                case "3":
                    changeMyPassword(userId);
                    break;

                case "4":
                    viewMyAccountStatus(userId);
                    break;

                case "9":
                    back = true;
                    break;

                case "0":
                    System.out.println("Exiting AetherGrid...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void viewActiveWorkloads() {

        WorkloadService service = new WorkloadService();

        ArrayList<Workload> workloads = service.getAllWorkloads();

        System.out.println("\n========== ACTIVE WORKLOADS ==========");

        boolean found = false;

        for (Workload workload : workloads) {

            String status = workload.getWorkloadStatus();

            if (status.equalsIgnoreCase("PENDING")
                    || status.equalsIgnoreCase("SCHEDULED")
                    || status.equalsIgnoreCase("WAITING")
                    || status.equalsIgnoreCase("RUNNING")) {

                found = true;

                System.out.println("-----------------------------------");
                System.out.println("Workload ID: " + workload.getWorkloadId());
                System.out.println("Name: " + workload.getWorkloadName());
                System.out.println("Type: " + workload.getWorkloadType());
                System.out.println("Priority: " + workload.getPriority());
                System.out.println("Status: " + status);
                System.out.println("CPU Required: " + workload.getRequiredCPU());
                System.out.println("RAM Required: " + workload.getRequiredRAM());
                System.out.println("GPU Required: " + workload.getRequiredGPU());
                System.out.println("Deadline: " + workload.getDeadline());
            }
        }

        if (!found) {
            System.out.println("No active workloads found.");
        }

        System.out.println("=====================================");
    }

    public static void viewWorkloadHistory() {

        WorkloadService service = new WorkloadService();

        ArrayList<Workload> workloads = service.getAllWorkloads();

        System.out.println("\n========== WORKLOAD HISTORY ==========");

        boolean found = false;

        for (Workload workload : workloads) {

            String status = workload.getWorkloadStatus();

            if (status.equalsIgnoreCase("COMPLETED")
                    || status.equalsIgnoreCase("FAILED")) {

                found = true;

                System.out.println("-----------------------------------");
                System.out.println("Workload ID: " + workload.getWorkloadId());
                System.out.println("Name: " + workload.getWorkloadName());
                System.out.println("Type: " + workload.getWorkloadType());
                System.out.println("Priority: " + workload.getPriority());
                System.out.println("Status: " + status);
                System.out.println("Submission Time: " + workload.getSubmissionTime());
                System.out.println("Deadline: " + workload.getDeadline());
            }
        }

        if (!found) {
            System.out.println("No completed or failed workloads found.");
        }

        System.out.println("======================================");
    }

    public static void inspectWorkloadDetails() {

        Scanner input = sc;

        System.out.println("\n========== INSPECT WORKLOAD ==========");

        try {

            System.out.print("Enter Workload ID: ");
            int workloadId = Integer.parseInt(input.nextLine());

            WorkloadService service = new WorkloadService();

            Workload workload = service.getWorkload(workloadId);

            if (workload == null) {
                System.out.println("No workload found with ID: " + workloadId);
                return;
            }

            System.out.println("\n========== WORKLOAD DETAILS ==========");
            System.out.println("Workload ID       : " + workload.getWorkloadId());
            System.out.println("User ID           : " + workload.getUserId());
            System.out.println("Workload Name     : " + workload.getWorkloadName());
            System.out.println("Workload Type     : " + workload.getWorkloadType());
            System.out.println("Priority          : " + workload.getPriority());
            System.out.println("Submission Time   : " + workload.getSubmissionTime());
            System.out.println("Deadline          : " + workload.getDeadline());
            System.out.println("Estimated Duration: " + workload.getEstimatedDuration() + " minutes");
            System.out.println("Required CPU      : " + workload.getRequiredCPU());
            System.out.println("Required RAM      : " + workload.getRequiredRAM());
            System.out.println("Required GPU      : " + workload.getRequiredGPU());
            System.out.println("Current Status    : " + workload.getWorkloadStatus());

            System.out.println("======================================");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Please enter a numeric Workload ID.");
        } catch (Exception e) {
            System.out.println("Error inspecting workload: " + e.getMessage());
        }
    }

    public static void cancelWorkload() {

        System.out.println("\n========== CANCEL WORKLOAD ==========");

        try {

            System.out.print("Enter Workload ID: ");
            int workloadId = Integer.parseInt(sc.nextLine());

            WorkloadService service = new WorkloadService();

            Workload workload = service.getWorkload(workloadId);

            if (workload == null) {
                System.out.println("Workload not found.");
                return;
            }

            String status = workload.getWorkloadStatus();

            if (status.equalsIgnoreCase("COMPLETED")
                    || status.equalsIgnoreCase("FAILED")
                    || status.equalsIgnoreCase("REJECTED")) {

                System.out.println("This workload cannot be cancelled.");
                System.out.println("Current Status: " + status);
                return;
            }

            System.out.println("\nWorkload Name: " + workload.getWorkloadName());
            System.out.println("Current Status: " + status);

            System.out.print("Are you sure you want to cancel this workload? (Y/N): ");
            String confirmation = sc.nextLine();

            if (confirmation.equalsIgnoreCase("Y")) {

                boolean updated = service.updateStatus(workloadId, "REJECTED");

                if (updated) {
                    System.out.println("Workload cancelled successfully.");
                    System.out.println("New Status: REJECTED");
                } else {
                    System.out.println("Unable to cancel workload.");
                }

            } else {
                System.out.println("Cancellation aborted.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid Workload ID. Enter a numeric ID.");
        } catch (Exception e) {
            System.out.println("Error cancelling workload: " + e.getMessage());
        }

        System.out.println("======================================");
    }

    public static void viewInfrastructureTopology() {

        InfrastructureService service = new InfrastructureService();

        ArrayList<DataCentre> dataCentres = service.getAllDataCentres();
        ArrayList<Cluster> clusters = service.getAllClusters();
        ArrayList<ComputerNode> nodes = service.getAllComputeNodes();

        System.out.println("\n========== INFRASTRUCTURE TOPOLOGY ==========");

        if (dataCentres.isEmpty()) {
            System.out.println("No data centres registered.");
            return;
        }

        for (DataCentre dc : dataCentres) {

            System.out.println("\nDATA CENTRE: " + dc.getName());
            System.out.println("ID: " + dc.getDataCentreId());
            System.out.println("Location: " + dc.getLocation());
            System.out.println("Status: " + dc.getStatus());

            boolean clusterFound = false;

            for (Cluster cluster : clusters) {

                if (cluster.getDataCentreId() == dc.getDataCentreId()) {

                    clusterFound = true;

                    System.out.println("\n  CLUSTER: " + cluster.getClusterName());
                    System.out.println("  Cluster ID: " + cluster.getClusterId());
                    System.out.println("  Status: " + cluster.getStatus());

                    boolean nodeFound = false;

                    for (ComputerNode node : nodes) {

                        if (node.getClusterId() == cluster.getClusterId()) {

                            nodeFound = true;

                            System.out.println("\n    COMPUTE NODE: " + node.getNodeName());
                            System.out.println("    Node ID: " + node.getNodeId());
                            System.out.println("    Status: " + node.getNodeStatus());

                            System.out.println("    CPU: "
                                    + node.getAvailableCPU() + "/"
                                    + node.getTotalCPU());

                            System.out.println("    RAM: "
                                    + node.getAvailableRAM() + "/"
                                    + node.getTotalRAM());

                            System.out.println("    GPU: "
                                    + node.getAvailableGPU() + "/"
                                    + node.getTotalGPU());
                        }
                    }

                    if (!nodeFound) {
                        System.out.println("    No compute nodes registered.");
                    }
                }
            }

            if (!clusterFound) {
                System.out.println("  No clusters registered.");
            }
        }

        System.out.println("\n==============================================");
    }

    public static void registerDataCentre() {

        System.out.println("\n========== REGISTER DATA CENTRE ==========");

        try {

            System.out.print("Enter Data Centre Name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter Data Centre Location: ");
            String location = sc.nextLine().trim();

            if (name.isEmpty() || location.isEmpty()) {
                System.out.println("Name and location cannot be empty.");
                return;
            }

            System.out.println("\nSelect Data Centre Status:");
            System.out.println("1. ACTIVE");
            System.out.println("2. INACTIVE");

            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            String status;

            switch (choice) {
                case "1":
                    status = "ACTIVE";
                    break;

                case "2":
                    status = "INACTIVE";
                    break;

                default:
                    System.out.println("Invalid status choice.");
                    return;
            }

            DataCentre dataCentre
                    = new DataCentre(0, name, location, status);

            InfrastructureService service
                    = new InfrastructureService();

            boolean added = service.addDataCentre(dataCentre);

            if (added) {
                System.out.println("\nData Centre registered successfully!");
                System.out.println("Name: " + name);
                System.out.println("Location: " + location);
                System.out.println("Status: " + status);
            } else {
                System.out.println("Data Centre registration failed.");
            }

        } catch (Exception e) {
            System.out.println("Error registering Data Centre: " + e.getMessage());
        }

        System.out.println("==========================================");
    }

    public static void registerCluster() {

        System.out.println("\n========== REGISTER CLUSTER ==========");

        try {

            InfrastructureService service = new InfrastructureService();

            // Display available data centres
            ArrayList<DataCentre> dataCentres = service.getAllDataCentres();

            if (dataCentres.isEmpty()) {
                System.out.println("No data centres available.");
                System.out.println("Please register a data centre first.");
                return;
            }

            System.out.println("\nAvailable Data Centres:");

            for (DataCentre dc : dataCentres) {
                System.out.println("--------------------------------");
                System.out.println("ID: " + dc.getDataCentreId());
                System.out.println("Name: " + dc.getName());
                System.out.println("Location: " + dc.getLocation());
                System.out.println("Status: " + dc.getStatus());
            }

            // Select data centre
            System.out.print("\nEnter Data Centre ID: ");
            int dataCentreId = Integer.parseInt(sc.nextLine());

            boolean validDataCentre = false;

            for (DataCentre dc : dataCentres) {
                if (dc.getDataCentreId() == dataCentreId
                        && dc.getStatus().equalsIgnoreCase("ACTIVE")) {
                    validDataCentre = true;
                    break;
                }
            }

            if (!validDataCentre) {
                System.out.println("Invalid or inactive Data Centre ID.");
                return;
            }

            // Enter cluster details
            System.out.print("Enter Cluster Name: ");
            String clusterName = sc.nextLine().trim();

            if (clusterName.isEmpty()) {
                System.out.println("Cluster name cannot be empty.");
                return;
            }

            System.out.println("\nSelect Cluster Status:");
            System.out.println("1. ACTIVE");
            System.out.println("2. INACTIVE");

            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            String status;

            switch (choice) {
                case "1":
                    status = "ACTIVE";
                    break;

                case "2":
                    status = "INACTIVE";
                    break;

                default:
                    System.out.println("Invalid status choice.");
                    return;
            }

            Cluster cluster = new Cluster(
                    0,
                    dataCentreId,
                    clusterName,
                    status
            );

            boolean added = service.addCluster(cluster);

            if (added) {
                System.out.println("\nCluster registered successfully!");
                System.out.println("Cluster Name: " + clusterName);
                System.out.println("Data Centre ID: " + dataCentreId);
                System.out.println("Status: " + status);
            } else {
                System.out.println("Cluster registration failed.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric ID.");
        } catch (Exception e) {
            System.out.println("Error registering cluster: " + e.getMessage());
        }

        System.out.println("======================================");
    }

    public static void registerComputeNode() {

        System.out.println("\n========== REGISTER COMPUTE NODE ==========");

        try {

            InfrastructureService service = new InfrastructureService();

            // Display available clusters
            ArrayList<Cluster> clusters = service.getAllClusters();

            if (clusters.isEmpty()) {
                System.out.println("No clusters available.");
                System.out.println("Please register a cluster first.");
                return;
            }

            System.out.println("\nAvailable Clusters:");

            for (Cluster cluster : clusters) {

                System.out.println("--------------------------------");
                System.out.println("Cluster ID: " + cluster.getClusterId());
                System.out.println("Cluster Name: " + cluster.getClusterName());
                System.out.println("Data Centre ID: " + cluster.getDataCentreId());
                System.out.println("Status: " + cluster.getStatus());
            }

            // Select cluster
            System.out.print("\nEnter Cluster ID: ");
            int clusterId = Integer.parseInt(sc.nextLine());

            boolean validCluster = false;

            for (Cluster cluster : clusters) {

                if (cluster.getClusterId() == clusterId
                        && cluster.getStatus().equalsIgnoreCase("ACTIVE")) {

                    validCluster = true;
                    break;
                }
            }

            if (!validCluster) {
                System.out.println("Invalid or inactive Cluster ID.");
                return;
            }

            // Node name
            System.out.print("Enter Compute Node Name: ");
            String nodeName = sc.nextLine().trim();

            if (nodeName.isEmpty()) {
                System.out.println("Node name cannot be empty.");
                return;
            }

            // Resource capacity
            System.out.print("Enter Total CPU Cores: ");
            int cpu = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Total RAM (GB): ");
            int ram = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Total GPU Units: ");
            int gpu = Integer.parseInt(sc.nextLine());

            if (cpu <= 0 || ram <= 0 || gpu < 0) {
                System.out.println("Invalid resource values.");
                System.out.println("CPU and RAM must be positive; GPU cannot be negative.");
                return;
            }

            System.out.println("\nSelect Node Status:");
            System.out.println("1. ACTIVE");
            System.out.println("2. INACTIVE");
            System.out.println("3. MAINTENANCE");

            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            String status;

            switch (choice) {
                case "1":
                    status = "ACTIVE";
                    break;

                case "2":
                    status = "INACTIVE";
                    break;

                case "3":
                    status = "MAINTENANCE";
                    break;

                default:
                    System.out.println("Invalid status choice.");
                    return;
            }

            ComputerNode node = new ComputerNode(
                    0,
                    clusterId,
                    nodeName,
                    cpu,
                    ram,
                    gpu,
                    cpu,
                    ram,
                    gpu,
                    status
            );

            boolean added = service.addComputeNode(node);

            if (added) {
                System.out.println("\nCompute Node registered successfully!");
                System.out.println("Node Name: " + nodeName);
                System.out.println("Cluster ID: " + clusterId);
                System.out.println("CPU: " + cpu + " cores");
                System.out.println("RAM: " + ram + " GB");
                System.out.println("GPU: " + gpu + " units");
                System.out.println("Status: " + status);
            } else {
                System.out.println("Compute Node registration failed.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter numeric values.");
        } catch (Exception e) {
            System.out.println("Error registering Compute Node: " + e.getMessage());
        }

        System.out.println("============================================");
    }

    public static void manageNodeMaintenance() {

        System.out.println("\n========== NODE MAINTENANCE ==========");

        try {

            InfrastructureService service = new InfrastructureService();

            ArrayList<ComputerNode> nodes = service.getAllComputeNodes();

            if (nodes.isEmpty()) {
                System.out.println("No compute nodes registered.");
                return;
            }

            // Display available nodes
            System.out.println("\nRegistered Compute Nodes:");

            for (ComputerNode node : nodes) {

                System.out.println("--------------------------------");
                System.out.println("Node ID: " + node.getNodeId());
                System.out.println("Node Name: " + node.getNodeName());
                System.out.println("Cluster ID: " + node.getClusterId());
                System.out.println("Current Status: " + node.getNodeStatus());
            }

            // Select node
            System.out.print("\nEnter Node ID: ");
            int nodeId = Integer.parseInt(sc.nextLine());

            boolean nodeExists = false;

            for (ComputerNode node : nodes) {
                if (node.getNodeId() == nodeId) {
                    nodeExists = true;
                    break;
                }
            }

            if (!nodeExists) {
                System.out.println("Invalid Node ID.");
                return;
            }

            // Select new status
            System.out.println("\nSelect New Node Status:");
            System.out.println("1. ACTIVE");
            System.out.println("2. INACTIVE");
            System.out.println("3. MAINTENANCE");

            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            String status;

            switch (choice) {
                case "1":
                    status = "ACTIVE";
                    break;

                case "2":
                    status = "INACTIVE";
                    break;

                case "3":
                    status = "MAINTENANCE";
                    break;

                default:
                    System.out.println("Invalid choice.");
                    return;
            }

            boolean updated = service.updateNodeStatus(nodeId, status);

            if (updated) {
                System.out.println("\nNode status updated successfully!");
                System.out.println("Node ID: " + nodeId);
                System.out.println("New Status: " + status);
            } else {
                System.out.println("Unable to update node status.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric Node ID.");
        } catch (Exception e) {
            System.out.println("Error managing node maintenance: "
                    + e.getMessage());
        }

        System.out.println("======================================");
    }

    public static void viewPendingWorkloadQueue() {

        System.out.println("\n========== PENDING WORKLOAD QUEUE ==========");

        try {

            WorkloadService service = new WorkloadService();

            ArrayList<Workload> workloads = service.getAllWorkloads();

            boolean found = false;
            int count = 0;

            for (Workload workload : workloads) {

                if (workload.getWorkloadStatus().equalsIgnoreCase("PENDING")) {

                    found = true;
                    count++;

                    System.out.println("\n------------------------------------");
                    System.out.println("Queue Position: " + count);
                    System.out.println("Workload ID: " + workload.getWorkloadId());
                    System.out.println("Name: " + workload.getWorkloadName());
                    System.out.println("Type: " + workload.getWorkloadType());
                    System.out.println("Priority: " + workload.getPriority());
                    System.out.println("Deadline: " + workload.getDeadline());

                    System.out.println("Required CPU: " + workload.getRequiredCPU());
                    System.out.println("Required RAM: " + workload.getRequiredRAM());
                    System.out.println("Required GPU: " + workload.getRequiredGPU());
                }
            }

            if (!found) {
                System.out.println("No pending workloads available.");
            } else {
                System.out.println("\nTotal Pending Workloads: " + count);
            }

        } catch (Exception e) {
            System.out.println("Error retrieving pending queue: " + e.getMessage());
        }

        System.out.println("=============================================");
    }

   
public static void configureSchedulingPolicy() {

    System.out.println("\n========== SCHEDULING POLICY CONFIGURATION ==========");

    System.out.println("Current Active Policy: " + activePolicyName);

    System.out.println("\nAvailable Scheduling Policies:");
    System.out.println("1. Priority Scheduling");
    System.out.println("2. Deadline Scheduling");
    System.out.println("0. Cancel");

    System.out.print("\nSelect Scheduling Policy: ");

    String choice = sc.nextLine();

    if ("0".equals(choice)) {
        System.out.println("Policy configuration cancelled.");
        return;
    }

    SchedulingPolicy policy =
            SchedulingPolicyFactory.createPolicy(choice);

    if (policy == null) {
        System.out.println("Invalid policy selection.");
        return;
    }

    schedulingService.setSchedulingPolicy(policy);

    activePolicyName = policy.getPolicyName();

    System.out.println("\n" + activePolicyName + " activated!");

    policy.displayPolicyDetails();

    System.out.println("=====================================================");
}


    public static void runDispatchCycle() {

        System.out.println("\n========== AETHERGRID DISPATCH CYCLE ==========");

        // Step 1: Get pending workloads
        WorkloadService workloadService = new WorkloadService();

        ArrayList<Workload> allWorkloads
                = workloadService.getAllWorkloads();
        ArrayList<Thread> executionThreads = new ArrayList<>();

        ArrayList<Workload> pendingWorkloads = new ArrayList<>();

        for (Workload workload : allWorkloads) {

            if ("PENDING".equalsIgnoreCase(workload.getWorkloadStatus())) {
                pendingWorkloads.add(workload);
            }
        }

        if (pendingWorkloads.isEmpty()) {
            System.out.println("No pending workloads available.");
            return;
        }

        // Step 2: Sort workloads using selected policy
        pendingWorkloads
                = schedulingService.scheduleWorkloads(pendingWorkloads);

        System.out.println("\nWorkload queue sorted successfully.");

        // Step 3: Get latest grid conditions
        EnergyService energyService = new EnergyService();

        GridCondition condition
                = energyService.getLatestGridCondition(1);

        if (condition == null) {
            System.out.println("\nNo grid conditions found.");
            System.out.println("Please add grid conditions before dispatching.");
            return;
        }

        // Step 4: Initialize services
        WorkloadAgent agent = new WorkloadAgent();

        InfrastructureService infrastructureService
                = new InfrastructureService();

        SchedulingDecisionService decisionService
                = new SchedulingDecisionService();

        ArrayList<ComputerNode> nodes
                = infrastructureService.getAllComputeNodes();

        // Step 5: Identify active policy ID
        int policyId = 1;

        if (schedulingService.getSchedulingPolicy() instanceof PriorityScheduling) {

            policyId = 1;

        } else if (schedulingService.getSchedulingPolicy() instanceof DeadlineScheduling) {

            policyId = 2;
        }

        // Step 6: Process each workload
        for (Workload workload : pendingWorkloads) {

            System.out.println("\n------------------------------------");
            System.out.println("Processing: " + workload.getWorkloadName());
            System.out.println("Workload ID: " + workload.getWorkloadId());

            // Ask the agent for a decision
            String decision
                    = agent.makeDecision(workload, condition);

            String reason
                    = agent.getDecisionReason(workload, condition);

            int selectedNodeId = 0;
            String finalDecision = decision;

            // Case 1: Execute immediately
            if ("EXECUTE_NOW".equalsIgnoreCase(decision)) {

                ComputerNode selectedNode = null;

                // Find a suitable active compute node
                for (ComputerNode node : nodes) {

                    if (node.hasSufficientResources(
                            workload.getRequiredCPU(),
                            workload.getRequiredRAM(),
                            workload.getRequiredGPU())) {

                        selectedNode = node;
                        break;
                    }
                }

                if (selectedNode != null) {

                    JobExecutor executor = new JobExecutor();

                    boolean started
                            = executor.startExecution(workload, selectedNode);
                    if (started) {

    selectedNodeId = selectedNode.getNodeId();

    workloadService.updateStatus(
            workload.getWorkloadId(), "RUNNING");

    System.out.println("Execution started successfully.");
    System.out.println("Selected Node: "
            + selectedNode.getNodeName());

    // Start this workload on a separate thread
    executeWorkloadConcurrently(
            workload, selectedNode, executor);
}
                     else {

                        finalDecision = "WAIT";

                        reason = "Execution could not start. "
                                + "Workload is waiting for available resources.";

                        workloadService.updateStatus(
                                workload.getWorkloadId(), "WAITING");

                        System.out.println(reason);
                    }

                } else {

                    finalDecision = "WAIT";

                    reason = "No active compute node has sufficient resources.";

                    workloadService.updateStatus(
                            workload.getWorkloadId(), "WAITING");

                    System.out.println(reason);
                }
            } // Case 2: Wait for better conditions
            else if ("WAIT".equalsIgnoreCase(decision)) {

                workloadService.updateStatus(
                        workload.getWorkloadId(), "WAITING");

                System.out.println("Workload is waiting.");
            } // Case 3: Reschedule workload
            else if ("RESCHEDULE".equalsIgnoreCase(decision)) {

                workloadService.updateStatus(
                        workload.getWorkloadId(), "WAITING");

                System.out.println("Workload requires rescheduling.");
            } // Case 4: Reject workload
            else if ("REJECT".equalsIgnoreCase(decision)) {

                workloadService.updateStatus(
                        workload.getWorkloadId(), "REJECTED");

                System.out.println("Workload rejected.");
            }

            // Step 7: Save scheduling decision in database
            boolean saved = decisionService.saveDecision(
                    workload.getWorkloadId(),
                    policyId,
                    selectedNodeId,
                    finalDecision,
                    reason,
                    LocalDateTime.now()
            );

            if (saved) {
                System.out.println("Scheduling decision saved.");
            } else {
                System.out.println("Warning: Could not save scheduling decision.");
            }

            System.out.println("Final Decision: " + finalDecision);
            System.out.println("Reason: " + reason);
        }

        System.out.println("\n========== DISPATCH CYCLE COMPLETED ==========");
    }

    public static void inspectExecutionLogs() {

        System.out.println("\n========== EXECUTION LOGS ==========");

        JobExecutionDAO executionDAO = new JobExecutionDAO();

        ArrayList<String> logs
                = executionDAO.getAllExecutionLogs();

        if (logs.isEmpty()) {
            System.out.println("No execution records found.");
            return;
        }

        for (String log : logs) {
            System.out.println("------------------------------------");
            System.out.println(log);
        }

        System.out.println("\n========== END OF EXECUTION LOGS ==========");
    }

    public static void viewCurrentGridConditions() {

        System.out.println("\n========== CURRENT GRID CONDITIONS ==========");

        try {

            System.out.print("Enter Data Centre ID: ");
            int dataCentreId = Integer.parseInt(sc.nextLine());

            EnergyService energyService = new EnergyService();

            GridCondition condition
                    = energyService.getLatestGridCondition(dataCentreId);

            if (condition == null) {

                System.out.println("No grid conditions found for this Data Centre.");
                return;
            }

            condition.displayDetails();

        } catch (NumberFormatException e) {

            System.out.println("Please enter a valid Data Centre ID.");
        }
    }

    public static void refreshGridTelemetry() {

        System.out.println("\n========== REFRESH GRID TELEMETRY ==========");

        try {

            System.out.print("Enter Data Centre ID: ");
            int dataCentreId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Electricity Price (per kWh): ");
            double electricityPrice = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Carbon Intensity: ");
            double carbonIntensity = Double.parseDouble(sc.nextLine());

            System.out.print("Enter Renewable Energy Percentage: ");
            double renewablePercentage = Double.parseDouble(sc.nextLine());

            GridCondition condition = new GridCondition(
                    0,
                    dataCentreId,
                    LocalDateTime.now(),
                    electricityPrice,
                    carbonIntensity,
                    renewablePercentage
            );

            EnergyService energyService = new EnergyService();

            boolean added = energyService.addGridCondition(condition);

            if (added) {

                System.out.println("\nGrid telemetry refreshed successfully!");
                System.out.println("Data Centre ID: " + dataCentreId);
                System.out.println("Recorded At: " + condition.getRecordedAt());

            } else {

                System.out.println("Unable to refresh grid telemetry.");
                System.out.println("Check the Data Centre ID and entered values.");
            }

        } catch (NumberFormatException e) {

            System.out.println("Invalid input. Please enter numeric values.");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void viewGridConditionHistory() {

        System.out.println("\n========== GRID CONDITION HISTORY ==========");

        EnergyService energyService = new EnergyService();

        ArrayList<GridCondition> conditions
                = energyService.getAllGridConditions();

        if (conditions.isEmpty()) {

            System.out.println("No grid condition history available.");
            return;
        }

        for (GridCondition condition : conditions) {

            System.out.println("\n------------------------------------");

            condition.displayDetails();
        }

        System.out.println("\n========== END OF GRID HISTORY ==========");
    }

    public static void viewEnergyAnalytics() {
        EnergyAnalytics analytics = new EnergyAnalytics();
        analytics.displayEnergyReport();
    }

    public static void viewCarbonAnalytics() {
        CarbonAnalytics analytics = new CarbonAnalytics();
        analytics.displayCarbonReport();
    }

    public static void generateSystemReport() {
        ReportGenerator reportGenerator = new ReportGenerator();
        reportGenerator.generateSystemSummary();
    }

    public static void viewMyProfile(int userId) {

        User user = userService.getUserProfile(userId);

        if (user == null) {
            System.out.println("Profile could not be found.");
            return;
        }

        System.out.println("\n========== MY PROFILE ==========");
        System.out.println("User ID       : " + user.getUserId());
        System.out.println("Name          : " + user.getName());
        System.out.println("Email         : " + user.getEmail());
        System.out.println("Role ID       : " + user.getRoleId());
        System.out.println("Account Status: " + user.getAccountStatus());
    }

    public static void updateMyProfile(int userId) {

        System.out.print("Enter new name: ");
        String name = sc.nextLine();

        System.out.print("Enter new email: ");
        String email = sc.nextLine();

        if (userService.updateUserProfile(userId, name, email)) {
            System.out.println("Profile updated successfully.");
        } else {
            System.out.println("Profile update failed.");
        }
    }

    public static void changeMyPassword(int userId) {

        System.out.print("Enter current password: ");
        String currentPassword = sc.nextLine();

        System.out.print("Enter new password: ");
        String newPassword = sc.nextLine();

        if (userService.changePassword(userId, currentPassword, newPassword)) {
            System.out.println("Password changed successfully.");
        } else {
            System.out.println("Password change failed.");
        }
    }

    public static void viewMyAccountStatus(int userId) {

        User user = userService.getUserProfile(userId);

        if (user == null) {
            System.out.println("Account could not be found.");
            return;
        }

        System.out.println("\nAccount Status: " + user.getAccountStatus());
    }

    public static boolean loginScreen() {

        System.out.println("\n========== AETHERGRID LOGIN ==========");

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        User user = authService.login(email, password);

        if (user == null) {
            System.out.println("Login unsuccessful.");
            return false;
        }

        String role = authService.getRoleName(user.getRoleId());

        if (role == null) {
            System.out.println("User role could not be retrieved.");
            return false;
        }

        UserSession.startSession(user, role);

        System.out.println("\nWelcome, " + user.getName() + "!");
        System.out.println("Role: " + role);

        return true;
    }

    public static void registrationScreen() {

        System.out.println("\n========== USER REGISTRATION ==========");

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Create password: ");
        String password = sc.nextLine();

        System.out.print("Enter an existing role name: ");
        String role = sc.nextLine();

        if (authService.registerUser(name, email, password, role)) {
            System.out.println("Registration successful. You can now log in.");
        } else {
            System.out.println("Registration unsuccessful.");
        }
    }
    public static void displayWorkloadAnalytics() {

    WorkloadDAO workloadDAO = new WorkloadDAO();

    ArrayList<Workload> workloads =
            workloadDAO.getAllWorkloads();

    WorkloadAnalytics analytics = new WorkloadAnalytics();

    analytics.displayWorkloadReport(workloads);
    analytics.exportWorkloadReport(workloads);
}
    public static void importWorkloadsFromCSV() {

    WorkloadCSVImporter importer = new WorkloadCSVImporter();

    importer.importWorkloads(
        "C:\\NetBeansProject\\AetherGrid\\workloads.csv"
    );
}
    public static void exportWorkloadAnalytics() {

    WorkloadDAO dao = new WorkloadDAO();

    ArrayList<Workload> workloads = dao.getAllWorkloads();

    WorkloadAnalytics analytics = new WorkloadAnalytics();

    analytics.exportWorkloadReport(workloads);
}
    
public static void executeWorkloadConcurrently(
        Workload workload,
        ComputerNode node,
        JobExecutor executor) {

    Thread executionThread = new Thread(() -> {

        try {

            System.out.println(
                    "\n[THREAD " + Thread.currentThread().getName()
                    + "] Executing: " + workload.getWorkloadName());

            // Simulate execution time.
            // One second per estimated minute, capped at 10 seconds.
            long executionTime = Math.min(
                    Math.max(workload.getEstimatedDuration() * 1000L, 2000L),
                    10000L
            );

            Thread.sleep(executionTime);

            boolean completed =
                    executor.completeExecution(workload, node);

            if (completed) {

                WorkloadService service = new WorkloadService();

                service.updateStatus(
                        workload.getWorkloadId(), "COMPLETED");

                System.out.println(
                        "[THREAD " + Thread.currentThread().getName()
                        + "] Job completed: " + workload.getWorkloadName());
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            boolean failed = executor.failExecution(workload, node);

            if (failed) {
                new WorkloadService().updateStatus(
                        workload.getWorkloadId(), "FAILED");
            }

            System.out.println("Execution interrupted: "
                    + workload.getWorkloadName());

        } catch (Exception e) {

            boolean failed = executor.failExecution(workload, node);

            if (failed) {
                new WorkloadService().updateStatus(
                        workload.getWorkloadId(), "FAILED");
            }

            System.out.println("Execution error: " + e.getMessage());
        }

    });

    executionThread.start();
}

}
