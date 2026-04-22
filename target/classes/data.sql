-- 1. Insert dummy users
INSERT IGNORE INTO users (id, name, email, phone_number, password, role, created_at) VALUES 
(100, 'Admin User', 'admin@pams.com', '9999999999', 'admin123', 'ADMIN', NOW()),
(101, 'Vedant Joshi', 'vedant@example.com', '9876543210', 'password123', 'USER', NOW()),
(102, 'Priya Kulkarni', 'priya.k@example.com', '8888888888', 'password123', 'USER', NOW()),
(103, 'Saurabh Deshmukh', 'saurabh.d@example.com', '7777777777', 'password123', 'USER', NOW()),
(104, 'Neha Chavan', 'neha.c@example.com', '6666666666', 'password123', 'USER', NOW());

-- 2. Insert dummy technicians
INSERT IGNORE INTO technicians (id, name, phone_number, specialization, available, created_at) VALUES 
(100, 'Ramesh Patil', '8111111111', 'Electrical', TRUE, NOW()),
(101, 'Suresh Kadam', '8111111112', 'Plumbing', TRUE, NOW()),
(102, 'Ganesh Shinde', '8111111113', 'Road Maintenance', FALSE, NOW()),
(103, 'Santosh Pawar', '8111111114', 'Civil', TRUE, NOW()),
(104, 'Amit Gaikwad', '8111111115', 'Electrical', TRUE, NOW());

-- 3. Insert dummy assets
INSERT IGNORE INTO assets (id, asset_name, asset_type, location, installed_on, status, created_at) VALUES 
(100, 'Street Light Pole A1', 'Streetlight', 'Karve Road, Kothrud, Pune', '2022-01-15', 'ACTIVE', NOW()),
(101, 'Water Pump 5HP', 'Water Supply', 'FC Road, Shivajinagar, Pune', '2021-05-20', 'MAINTENANCE', NOW()),
(102, 'Public Park Bench', 'Furniture', 'Saras Baug, Swargate, Pune', '2020-11-10', 'ACTIVE', NOW()),
(103, 'Road Junction Signal', 'Signal', 'Hinjewadi Phase 1, Pune', '2023-02-05', 'DAMAGED', NOW()),
(104, 'Drainage Cover', 'Infrastructure', 'Baner Road, near D Mart, Pune', '2019-08-14', 'ACTIVE', NOW()),
(105, 'Street Light Pole B2', 'Streetlight', 'Viman Nagar, Pune', '2022-06-11', 'ACTIVE', NOW()),
(106, 'Bus Stop Shelter', 'Infrastructure', 'Magarpatta City, Hadapsar, Pune', '2018-03-22', 'ACTIVE', NOW()),
(107, 'Water Tank Valve', 'Water Supply', 'Wakad Bridge, Pune', '2021-09-30', 'MAINTENANCE', NOW());

-- 4. Insert dummy complaints
INSERT IGNORE INTO complaints (id, asset_name, location, description, fault_date, status, user_id, technician_id, created_at) VALUES 
(100, 'Street Light Pole A1', 'Karve Road, Kothrud, Pune', 'The light is flickering continuously since last night.', '2024-05-01', 'RESOLVED', 101, 100, NOW()),
(101, 'Water Pump 5HP', 'FC Road, Shivajinagar, Pune', 'Water pump is leaking heavily, wasting water.', '2024-05-15', 'IN_PROGRESS', 102, 101, NOW()),
(102, 'Road Junction Signal', 'Hinjewadi Phase 1, Pune', 'The red light on the signal is completely broken.', '2024-05-20', 'PENDING', 103, NULL, NOW()),
(103, 'Drainage Cover', 'Baner Road, near D Mart, Pune', 'The cover is cracked, potential accident risk.', '2024-05-22', 'PENDING', 104, NULL, NOW()),
(104, 'Water Tank Valve', 'Wakad Bridge, Pune', 'Valve is stuck and no water is coming through.', '2024-05-18', 'IN_PROGRESS', 101, 101, NOW());

-- 5. Insert dummy maintenance_logs
INSERT IGNORE INTO maintenance_logs (id, complaint_id, technician_id, action_taken, log_date) VALUES 
(100, 100, 100, 'Inspected the connection, replaced the faulty bulb.', '2024-05-02 10:30:00'),
(101, 100, 100, 'Testing done, issues resolved and case closed.', '2024-05-02 11:45:00'),
(102, 101, 101, 'Visited the site, need to bring a replacement valve sealing kit.', '2024-05-16 14:00:00'),
(103, 104, 101, 'Applied rust remover on valve, will need a day to check if it loosens up.', '2024-05-19 09:30:00');
