CREATE DATABASE IF NOT EXISTS aethergrid_db;

USE aethergrid_db;

CREATE TABLE ROLES (
    role_id INT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255)
) ENGINE=InnoDB;

CREATE TABLE USERS (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role_id INT NOT NULL,
    account_status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_users_roles
        FOREIGN KEY (role_id)
        REFERENCES ROLES(role_id),

    CONSTRAINT chk_user_status
        CHECK (account_status IN ('ACTIVE', 'INACTIVE', 'SUSPENDED'))
) ENGINE=InnoDB;

CREATE TABLE DATA_CENTRES (
    data_centre_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    location VARCHAR(150) NOT NULL,
    status VARCHAR(20) DEFAULT 'ACTIVE',

    CONSTRAINT chk_dc_status
        CHECK (status IN ('ACTIVE', 'INACTIVE', 'MAINTENANCE'))
) ENGINE=InnoDB;

CREATE TABLE CLUSTERS (
    cluster_id INT AUTO_INCREMENT PRIMARY KEY,
    data_centre_id INT NOT NULL,
    cluster_name VARCHAR(100) NOT NULL,
    status VARCHAR(20) DEFAULT 'ACTIVE',

    CONSTRAINT fk_clusters_datacentres
        FOREIGN KEY (data_centre_id)
        REFERENCES DATA_CENTRES(data_centre_id),

    CONSTRAINT uq_cluster_name
        UNIQUE (data_centre_id, cluster_name),

    CONSTRAINT chk_cluster_status
        CHECK (status IN ('ACTIVE', 'INACTIVE', 'MAINTENANCE'))
) ENGINE=InnoDB;

CREATE TABLE COMPUTE_NODES (
    node_id INT AUTO_INCREMENT PRIMARY KEY,
    cluster_id INT NOT NULL,
    node_name VARCHAR(100) NOT NULL,

    total_cpu INT NOT NULL,
    total_ram INT NOT NULL,
    total_gpu INT NOT NULL DEFAULT 0,

    available_cpu INT NOT NULL,
    available_ram INT NOT NULL,
    available_gpu INT NOT NULL DEFAULT 0,

    node_status VARCHAR(20) DEFAULT 'ACTIVE',

    CONSTRAINT fk_nodes_clusters
        FOREIGN KEY (cluster_id)
        REFERENCES CLUSTERS(cluster_id),

    CONSTRAINT uq_node_name
        UNIQUE (cluster_id, node_name),

    CONSTRAINT chk_node_capacity
        CHECK (
            total_cpu >= 0 AND
            total_ram >= 0 AND
            total_gpu >= 0 AND
            available_cpu >= 0 AND
            available_ram >= 0 AND
            available_gpu >= 0 AND
            available_cpu <= total_cpu AND
            available_ram <= total_ram AND
            available_gpu <= total_gpu
        ),

    CONSTRAINT chk_node_status
        CHECK (node_status IN ('ACTIVE', 'INACTIVE', 'MAINTENANCE'))
) ENGINE=InnoDB;

CREATE TABLE WORKLOADS (
    workload_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,

    workload_name VARCHAR(100) NOT NULL,
    workload_type VARCHAR(30) NOT NULL,
    priority VARCHAR(20) NOT NULL,

    submission_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    deadline DATETIME NOT NULL,
    estimated_duration INT NOT NULL,

    required_cpu INT NOT NULL,
    required_ram INT NOT NULL,
    required_gpu INT NOT NULL DEFAULT 0,

    workload_status VARCHAR(30) DEFAULT 'PENDING',

    CONSTRAINT fk_workloads_users
        FOREIGN KEY (user_id)
        REFERENCES USERS(user_id),

    CONSTRAINT chk_workload_type
        CHECK (
            workload_type IN (
                'TRAINING',
                'INFERENCE',
                'ANALYTICS',
                'BATCH_PROCESSING'
            )
        ),

    CONSTRAINT chk_workload_priority
        CHECK (priority IN ('HIGH', 'MEDIUM', 'LOW')),

    CONSTRAINT chk_workload_status
        CHECK (
            workload_status IN (
                'PENDING',
                'SCHEDULED',
                'WAITING',
                'RUNNING',
                'COMPLETED',
                'FAILED',
                'REJECTED'
            )
        ),

    CONSTRAINT chk_workload_resources
        CHECK (
            estimated_duration > 0 AND
            required_cpu > 0 AND
            required_ram > 0 AND
            required_gpu >= 0
        ),

    CONSTRAINT chk_workload_deadline
        CHECK (deadline > submission_time)
) ENGINE=InnoDB;

CREATE TABLE GRID_CONDITIONS (
    condition_id INT AUTO_INCREMENT PRIMARY KEY,
    data_centre_id INT NOT NULL,

    recorded_at DATETIME DEFAULT CURRENT_TIMESTAMP,

    electricity_price DECIMAL(10,4) NOT NULL,
    carbon_intensity DECIMAL(10,4) NOT NULL,
    renewable_percentage DECIMAL(5,2) NOT NULL,

    CONSTRAINT fk_grid_datacentres
        FOREIGN KEY (data_centre_id)
        REFERENCES DATA_CENTRES(data_centre_id),

    CONSTRAINT chk_grid_values
        CHECK (
            electricity_price >= 0 AND
            carbon_intensity >= 0 AND
            renewable_percentage BETWEEN 0 AND 100
        )
) ENGINE=InnoDB;

CREATE TABLE SCHEDULING_POLICIES (
    policy_id INT AUTO_INCREMENT PRIMARY KEY,
    policy_name VARCHAR(100) NOT NULL UNIQUE,
    policy_description VARCHAR(255),
    policy_status VARCHAR(20) DEFAULT 'ACTIVE',

    CONSTRAINT chk_policy_status
        CHECK (policy_status IN ('ACTIVE', 'INACTIVE'))
) ENGINE=InnoDB;

CREATE TABLE SCHEDULING_DECISIONS (
    decision_id INT AUTO_INCREMENT PRIMARY KEY,

    workload_id INT NOT NULL,
    policy_id INT NOT NULL,
    selected_node_id INT NULL,

    decision_type VARCHAR(30) NOT NULL,
    decision_reason VARCHAR(255),

    scheduled_time DATETIME NULL,
    decision_timestamp DATETIME DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_decisions_workloads
        FOREIGN KEY (workload_id)
        REFERENCES WORKLOADS(workload_id),

    CONSTRAINT fk_decisions_policies
        FOREIGN KEY (policy_id)
        REFERENCES SCHEDULING_POLICIES(policy_id),

    CONSTRAINT fk_decisions_nodes
        FOREIGN KEY (selected_node_id)
        REFERENCES COMPUTE_NODES(node_id),

    CONSTRAINT chk_decision_type
        CHECK (
            decision_type IN (
                'EXECUTE_NOW',
                'WAIT',
                'RESCHEDULE',
                'REJECT'
            )
        )
) ENGINE=InnoDB;

CREATE TABLE RESOURCE_ALLOCATIONS (
    allocation_id INT AUTO_INCREMENT PRIMARY KEY,

    workload_id INT NOT NULL,
    node_id INT NOT NULL,

    allocated_cpu INT NOT NULL,
    allocated_ram INT NOT NULL,
    allocated_gpu INT NOT NULL DEFAULT 0,

    allocation_status VARCHAR(20) DEFAULT 'RESERVED',

    allocated_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    released_at DATETIME NULL,

    CONSTRAINT fk_allocations_workloads
        FOREIGN KEY (workload_id)
        REFERENCES WORKLOADS(workload_id),

    CONSTRAINT fk_allocations_nodes
        FOREIGN KEY (node_id)
        REFERENCES COMPUTE_NODES(node_id),

    CONSTRAINT chk_allocation_resources
        CHECK (
            allocated_cpu > 0 AND
            allocated_ram > 0 AND
            allocated_gpu >= 0
        ),

    CONSTRAINT chk_allocation_status
        CHECK (allocation_status IN ('RESERVED', 'RELEASED'))
) ENGINE=InnoDB;

CREATE TABLE JOB_EXECUTIONS (
    execution_id INT AUTO_INCREMENT PRIMARY KEY,

    workload_id INT NOT NULL,
    node_id INT NOT NULL,

    start_time DATETIME NULL,
    end_time DATETIME NULL,

    execution_status VARCHAR(30) DEFAULT 'RUNNING',
    failure_reason VARCHAR(255),

    CONSTRAINT fk_executions_workloads
        FOREIGN KEY (workload_id)
        REFERENCES WORKLOADS(workload_id),

    CONSTRAINT fk_executions_nodes
        FOREIGN KEY (node_id)
        REFERENCES COMPUTE_NODES(node_id),

    CONSTRAINT chk_execution_status
        CHECK (
            execution_status IN (
                'RUNNING',
                'COMPLETED',
                'FAILED'
            )
        )
) ENGINE=InnoDB;

CREATE TABLE ENERGY_RECORDS (
    energy_record_id INT AUTO_INCREMENT PRIMARY KEY,

    execution_id INT NOT NULL,

    energy_consumed_kwh DECIMAL(10,4) NOT NULL,
    electricity_cost DECIMAL(10,4) NOT NULL,
    carbon_emissions DECIMAL(12,4) NOT NULL,

    recorded_at DATETIME DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_energy_executions
        FOREIGN KEY (execution_id)
        REFERENCES JOB_EXECUTIONS(execution_id),

    CONSTRAINT chk_energy_values
        CHECK (
            energy_consumed_kwh >= 0 AND
            electricity_cost >= 0 AND
            carbon_emissions >= 0
        )
) ENGINE=InnoDB;

CREATE TABLE AUDIT_LOGS (
    log_id INT AUTO_INCREMENT PRIMARY KEY,

    user_id INT NULL,

    action VARCHAR(100) NOT NULL,
    entity_type VARCHAR(50),
    entity_id INT,

    action_timestamp DATETIME DEFAULT CURRENT_TIMESTAMP,
    details VARCHAR(500),

    CONSTRAINT fk_audit_users
        FOREIGN KEY (user_id)
        REFERENCES USERS(user_id)
        ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE INDEX idx_workloads_user
ON WORKLOADS(user_id);

CREATE INDEX idx_workloads_status_priority
ON WORKLOADS(workload_status, priority);

CREATE INDEX idx_workloads_deadline
ON WORKLOADS(deadline);

CREATE INDEX idx_grid_datacentre_time
ON GRID_CONDITIONS(data_centre_id, recorded_at);

CREATE INDEX idx_decisions_workload
ON SCHEDULING_DECISIONS(workload_id);

CREATE INDEX idx_allocations_node_status
ON RESOURCE_ALLOCATIONS(node_id, allocation_status);

CREATE INDEX idx_executions_status
ON JOB_EXECUTIONS(execution_status);

CREATE INDEX idx_energy_execution
ON ENERGY_RECORDS(execution_id);

INSERT INTO ROLES (role_name, description)
VALUES
('ADMIN', 'Manages users, infrastructure and system policies'),
('WORKLOAD_SUBMITTER', 'Submits and monitors computing workloads'),
('OPERATIONS_ENGINEER', 'Monitors nodes and job execution'),
('ENERGY_MANAGER', 'Manages electricity and carbon data');

INSERT INTO SCHEDULING_POLICIES
(policy_name, policy_description)
VALUES
('PRIORITY_BASED', 'Schedules workloads according to priority'),
('EARLIEST_DEADLINE_FIRST', 'Prioritises workloads with earliest deadlines'),
('ENERGY_AWARE', 'Considers electricity price and energy conditions'),
('CARBON_AWARE', 'Considers carbon intensity when scheduling workloads');

SHOW TABLES;
SELECT * FROM ROLES;

SELECT * FROM SCHEDULING_POLICIES;