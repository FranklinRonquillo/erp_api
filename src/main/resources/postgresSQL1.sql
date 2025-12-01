-- Modules
INSERT INTO public.modules(id, is_active, name) 
VALUES (1, true, 'users');
INSERT INTO public.modules(id, is_active, name, parent_id) 
VALUES (2, true, 'roles', 1);
INSERT INTO public.modules(id, is_active, name) 
VALUES (3, true, 'products');
INSERT INTO public.modules(id, is_active, name, parent_id) 
VALUES (4, true, 'brands', 3);
INSERT INTO public.modules(id, is_active, name, parent_id) 
VALUES (5, true, 'measurement_units', 3);
INSERT INTO public.modules(id, is_active, name, parent_id) 
VALUES (6, true, 'tags', 3);
INSERT INTO public.modules(id, is_active, name, parent_id) 
VALUES (7, true, 'categories', 3);
INSERT INTO public.modules(id, is_active, name, parent_id) 
VALUES (8, true, 'product_types', 3);
INSERT INTO public.modules(id, is_active, name) 
VALUES (9, true, 'transactions');
INSERT INTO public.modules(id, is_active, name) 
VALUES (10, true, 'manufacture_orders');
INSERT INTO public.modules(id, is_active, name) 
VALUES (11, true, 'workers');
INSERT INTO public.modules(id, is_active, name, parent_id) 
VALUES (12, true, 'manufacture_work', 11);
ALTER SEQUENCE public.modules_id_seq RESTART 13;

-- Module Dependencies
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(1, 1, 2);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(2, 2, 1);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(3, 4, 3);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(4, 5, 3);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(5, 6, 3);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(6, 7, 3);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(7, 8, 3);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(8, 3, 4);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(9, 3, 5);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(10, 3, 6);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(11, 3, 7);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(12, 3, 8);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(13, 10, 3);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(14, 12, 11);
INSERT INTO public.module_dependencies (id, dependency_id, dependant_id) 
VALUES(15, 9, 3);
ALTER SEQUENCE public.module_dependencies_id_seq RESTART 16;

-- Permissions
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (1, 1, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (2, 1, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (3, 1, 3, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (4, 2, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (5, 2, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (6, 2, 3, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (7, 3, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (8, 3, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (9, 3, 3, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (10, 4, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (11, 4, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (12, 4, 3, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (13, 5, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (14, 5, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (15, 5, 3, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (16, 6, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (17, 6, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (18, 6, 3, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (19, 7, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (20, 7, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (21, 7, 3, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (22, 8, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (23, 8, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (24, 8, 3, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (25, 9, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (26, 9, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (27, 9, 3, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (28, 10, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (29, 10, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (30, 10, 3, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (31, 11, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (32, 11, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (33, 11, 3, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (34, 12, 1, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (35, 12, 2, 1);
INSERT INTO public.permissions(id, modules_id, permission_types_id, roles_id) VALUES (36, 12, 3, 1);
ALTER SEQUENCE public.permissions_id_seq RESTART 37;

-- User --SuperPass123--
INSERT INTO public.users(
    id, created_at, email, first_name, is_superadmin, last_name, password, personal_id, phone,  personal_id_type_id, role_id, user_status_id)
VALUES (1, '2022-02-16', 'superadmin@flexiespumas.com.co', 'SuperAdmin', true, 'SuperAdmin', '$2a$10$6zti15vl2lnM1xFp0WW8M.SajRdKNZz66zp42T5WCE4/Tcw3/dc3G', 'XXXX', '0000', 1, 1, 1);
ALTER SEQUENCE public.users_id_seq RESTART 2;

-- ProductStatus
INSERT INTO public.product_status(id, name) VALUES (1,'Active');
INSERT INTO public.product_status(id, name) VALUES (2,'Inactive');
INSERT INTO public.product_status(id, name) VALUES (3,'Restock');
ALTER SEQUENCE public.product_status_id_seq RESTART 4;

-- Category
INSERT INTO public.categories(id, name, is_active, parent_id) VALUES (1,'Bloque', true, null);
INSERT INTO public.categories(id, name, is_active, parent_id) VALUES (2,'Lamina', true, null);
ALTER SEQUENCE public.categories_id_seq RESTART 3;

-- ProductTypes
INSERT INTO public.product_types(id, name, is_active) VALUES (1,'Base', true);
INSERT INTO public.product_types(id, name, is_active) VALUES (2,'Measurable', true);
ALTER SEQUENCE public.product_types_id_seq RESTART 3;

-- Brand
INSERT INTO public.brands(id, name, is_active) VALUES (1,'Flexiespumas', true);
ALTER SEQUENCE public.brands_id_seq RESTART 2;

-- MeasurementUnit
INSERT INTO public.measurement_units(id, name, abbr, is_active) VALUES (1,'Unidad', 'Unt',true);
ALTER SEQUENCE public.measurement_units_id_seq RESTART 2;

-- TransactionStatus
INSERT INTO public.transaction_status (id, name) VALUES(1, 'Processed');
INSERT INTO public.transaction_status (id, name) VALUES(2, 'Locked');
INSERT INTO public.transaction_status (id, name) VALUES(3, 'Unlocked');
ALTER SEQUENCE public.transaction_status_id_seq RESTART 4;

-- TransactionTypes
INSERT INTO public.transaction_type (id, name) VALUES(1, 'Entry');
INSERT INTO public.transaction_type (id, name) VALUES(2, 'Output');
ALTER SEQUENCE public.transaction_type_id_seq RESTART 3;

-- Provider
INSERT INTO public.providers (id, is_active, name) VALUES(1, true, 'Andina de Materiales');
ALTER SEQUENCE public.providers_id_seq RESTART 2;

-- Client
INSERT INTO public.clients (id, is_active, name) VALUES(1, true, 'Nelumbo Consultores');
ALTER SEQUENCE public.clients_id_seq RESTART 2;

-- ManufactureOrderStatus
INSERT INTO public.manufacture_order_status (id, is_active, name) VALUES(1, true, 'Executed');
INSERT INTO public.manufacture_order_status (id, is_active, name) VALUES(2, true, 'Paused');
INSERT INTO public.manufacture_order_status (id, is_active, name) VALUES(3, true, 'InProgress');
INSERT INTO public.manufacture_order_status (id, is_active, name) VALUES(4, true, 'Cancelled');
INSERT INTO public.manufacture_order_status (id, is_active, name) VALUES(5, true, 'Unfinished');
INSERT INTO public.manufacture_order_status (id, is_active, name) VALUES(6, true, 'Delayed');
INSERT INTO public.manufacture_order_status (id, is_active, name) VALUES(7, true, 'Scheduled');
INSERT INTO public.manufacture_order_status (id, is_active, name) VALUES(8, true, 'Create_Transaction');
ALTER SEQUENCE public.manufacture_order_status_id_seq RESTART 9;

-- InventoryAffection
INSERT INTO public.inventory_affections (id, is_active, name) VALUES(1, true, 'Reserve');
INSERT INTO public.inventory_affections (id, is_active, name) VALUES(2, true, 'Free');
ALTER SEQUENCE public.inventory_affections_id_seq RESTART 3;

--ManufactureOrderScheduletype
INSERT INTO public.manufacture_order_schedule_types (id, is_active, name) VALUES(1, true, 'Weekly');
INSERT INTO public.manufacture_order_schedule_types (id, is_active, name) VALUES(2, true, 'Biweekly');
INSERT INTO public.manufacture_order_schedule_types (id, is_active, name) VALUES(3, true, 'Monthly');
INSERT INTO public.manufacture_order_schedule_types (id, is_active, name) VALUES(4, true, 'Quarterly');
INSERT INTO public.manufacture_order_schedule_types (id, is_active, name) VALUES(5, true, 'Once');
ALTER SEQUENCE public.manufacture_order_schedule_types_id_seq RESTART 6;

-- ManufactureOrderProductStatus
INSERT INTO public.manufacture_order_product_status (id, is_active, name) VALUES(1, true, 'available');
INSERT INTO public.manufacture_order_product_status (id, is_active, name) VALUES(2, true, 'restricted_to_alternatives');
INSERT INTO public.manufacture_order_product_status (id, is_active, name) VALUES(3, true, 'restricted_to_production');
INSERT INTO public.manufacture_order_product_status (id, is_active, name) VALUES(4, true, 'restricted');
INSERT INTO public.manufacture_order_product_status (id, is_active, name) VALUES(5, true, 'unavailable');
INSERT INTO public.manufacture_order_product_status (id, is_active, name) VALUES(6, true, 'available_through_alternatives');
INSERT INTO public.manufacture_order_product_status (id, is_active, name) VALUES(7, true, 'available_through_formula');
ALTER SEQUENCE public.manufacture_order_product_status_id_seq RESTART 8;