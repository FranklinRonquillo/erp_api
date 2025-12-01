-- UserStatus
INSERT INTO public.user_status(id, name)
VALUES (1, 'active');
INSERT INTO public.user_status(id, name)
VALUES (2, 'inactive');
INSERT INTO public.user_status(id, name)
VALUES (3, 'locked');
INSERT INTO public.user_status(id, name)
VALUES (4, 'suspended');
ALTER SEQUENCE public.user_status_id_seq RESTART 1000;

-- PersonalIdTypes
INSERT INTO public.personal_id_types(id, name)
VALUES (1, 'CC');
INSERT INTO public.personal_id_types(id, name)
VALUES (2, 'PA');
INSERT INTO public.personal_id_types(id, name)
VALUES (3, 'CE');
INSERT INTO public.personal_id_types(id, name)
VALUES (4, 'NIT');
INSERT INTO public.personal_id_types(id, name)
VALUES (5, 'RUT');
ALTER SEQUENCE public.personal_id_types_id_seq RESTART 6;

-- ProfileStatus
INSERT INTO public.profile_status(id, name)
VALUES (1, 'active');
INSERT INTO public.profile_status(id, name)
VALUES (2, 'draft');
INSERT INTO public.profile_status(id, name)
VALUES (3, 'fired');
INSERT INTO public.profile_status(id, name)
VALUES (4, 'suspended');
ALTER SEQUENCE public.user_status_id_seq RESTART 1000;

--Setting parameter
INSERT INTO public.setting_parameters
    (id, "name", "type", value)
VALUES (1, 'country', 'json', '{"name":"Colombia","code":"CO","flag":"flag_co.png"}');

INSERT INTO public.setting_parameters
    (id, "name", "type", value)
VALUES (2, 'country', 'json', '{"name":"Mexico","code":"MX","flag":"flag_mx.jpg"}');

INSERT INTO public.setting_parameters
    (id, "name", "type", value)
VALUES (3, 'time_format', 'int', '12');

INSERT INTO public.setting_parameters
    (id, "name", "type", value)
VALUES (4, 'time_format', 'int', '24');

INSERT INTO public.setting_parameters
    (id, "name", "type", value)
VALUES (5, 'holidays_co', 'json',
--         '{"holidays":[{"date":"2024-01-01","name":"Año Nuevo"},{"date":"2024-01-08","name":"Día de los Reyes Magos"},{"date":"2024-03-25","name":"Día de San José"},{"date":"2024-03-28","name":"Jueves Santo"},{"date":"2024-03-29","name":"Viernes Santo"},{"date":"2024-05-01","name":"Día del Trabajo"},{"date":"2024-05-13","name":"Ascensión del Señor"},{"date":"2024-06-03","name":"Corpus Christi"},{"date":"2024-06-10","name":"Día del Sagrado Corazón de Jesús"},{"date":"2024-07-01","name":"Día de San Pedro y San Pablo"},{"date":"2024-07-20","name":"Día de la Independencia"},{"date":"2024-08-07","name":"Batalla de Boyacá"},{"date":"2024-08-19","name":"Asunción de la Virgen"},{"date":"2024-10-14","name":"Día de la Raza"},{"date":"2024-11-04","name":"Día de Todos los Santos"},{"date":"2024-11-11","name":"Independencia de Cartagena"},{"date":"2024-12-08","name":"Día de la Inmaculada Concepción"},{"date":"2024-12-25","name":"Navidad"}]}');
        '{"holidays": [{"date": "2025-01-01","name": "Año Nuevo"},{"date": "2025-01-06","name": "Día de los Reyes Magos"},{"date": "2025-03-24","name": "Día de San José"},{"date": "2025-04-17","name": "Jueves Santo"},{"date": "2025-04-18","name": "Viernes Santo"},{"date": "2025-05-01","name": "Día del Trabajo"},{"date": "2025-06-02","name": "Ascensión del Señor"},{"date": "2025-06-23","name": "Corpus Christi"},{"date": "2025-06-30","name": "Día de San Pedro y San Pablo"},{"date": "2025-07-20","name": "Día de la Independencia"},{"date": "2025-08-07","name": "Batalla de Boyacá"},{"date": "2025-08-19","name": "Asunción de la Virgen"},{"date": "2025-10-13","name": "Día de la Raza"},{"date": "2025-11-03","name": "Día de Todos los Santos"},{"date": "2025-11-17","name": "Independencia de Cartagena"},{"date": "2025-12-08","name": "Día de la Inmaculada Concepción"},{"date": "2025-12-25","name": "Navidad"}]}');

INSERT INTO public.setting_parameters
    (id, "name", "type", value)
VALUES (6, 'holidays_mx', 'json',
--         '{"holidays":[{"date":"2024-01-01","name":"Año Nuevo"},{"date":"2024-02-05","name":"Día de la Constitución"},{"date":"2024-03-18","name":"Natalicio de Benito Juárez"},{"date":"2024-05-01","name":"Día del Trabajo"},{"date":"2024-06-02","name":"Elecciones federales y locales"},{"date":"2024-09-16","name":"Día de la Independencia"},{"date":"2024-10-01","name":"Día de la transmisión del Poder Ejecutivo Federal"},{"date":"2024-11-18","name":"Revolución Mexicana"},{"date":"2024-12-12","name":"Día de la Virgen de Guadalupe"},{"date":"2024-12-25","name":"Navidad"}]}');
        '{"holidays": [{"date": "2025-01-01","name": "Año nuevo"},{"date": "2025-02-03","name": "Día de la constitución"},{"date": "2025-03-17","name": "Natalicio de benito juárez"},{"date": "2025-05-01","name": "Día del trabajo"},{"date": "2025-09-16","name": "Día de la independencia"},{"date": "2025-11-17","name": "Revolución mexicana"},{"date": "2025-12-12","name": "Día de la virgen de guadalupe"},{"date": "2025-12-25","name": "Navidad"}]}');

ALTER SEQUENCE public.setting_parameters_id_seq RESTART 1000;


--Setting
INSERT INTO public.settings
(id, accepted_terms, license_from, license_to, license_type_name, "name", uses_default_holidays, country,
 time_format)
VALUES (1, false, '2024-01-01 01:00:00', '2027-12-31 23:00:00', 'Premium', 'Macropay', false, null, null);
ALTER SEQUENCE public.settings_id_seq RESTART 1000;

--IntegrationRegisterTypes
INSERT INTO public.integration_register_types (id, "name")
VALUES (1, 'Automático');
INSERT INTO public.integration_register_types (id, "name")
VALUES (2, 'Manual');
ALTER SEQUENCE public.integration_register_types_id_seq RESTART 1000;

--IntegrationRegisterStatus
INSERT INTO public.integration_profile_status (id, "name")
VALUES (1, 'PENDING');
INSERT INTO public.integration_profile_status (id, "name")
VALUES (2, 'REGISTERED');
INSERT INTO public.integration_profile_status (id, "name")
VALUES (3, 'ERROR_WITH_PROFILE');
INSERT INTO public.integration_profile_status (id, "name")
VALUES (4, 'ERROR_IN_PLATFORM');
ALTER SEQUENCE public.integration_profile_status_id_seq RESTART 1000;

--IntegrationEmailEntities
INSERT INTO public.integration_email_entities (id, "label", "name")
VALUES (1, 'Datos personales', 'profiles');
INSERT INTO public.integration_email_entities (id, "label", "name")
VALUES (2, 'Cargos', 'work_positions');
INSERT INTO public.integration_email_entities (id, "label", "name")
VALUES (3, 'Puesto', 'work_position_categories');
INSERT INTO public.integration_email_entities (id, "label", "name")
VALUES (4, 'Sucursal', 'stores');
INSERT INTO public.integration_email_entities (id, "label", "name")
VALUES (5, 'Centros de costos', 'cost_centers');
ALTER SEQUENCE public.integration_email_entities_id_seq RESTART 1000;

--IntegrationEmailColumns
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(1, 'Primer Nombre', 'first_name', 1, 'Primer Nombre');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(2, 'Primer Apellido', 'last_name', 1, 'Primer Apellido');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(3, 'Sexo', 'Sexo', 1, 'Sexo');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(4, 'Estado civil', 'Estado civil', 1, 'Estado civil');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(5, 'Fecha de contratación', 'hired_date', 1, 'Fecha de contratación');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(6, 'Fecha de nacimiento', 'Fecha de nacimiento', 1, 'Fecha de nacimiento');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(7, 'Email personal', 'email', 1, 'Email personal');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(8, 'Número telefónico', 'phone_number', 1, 'Número telefónico');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(9, 'Código', 'code', 3, 'Código del puesto');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(10, 'Nombre', 'denomination', 3, 'Puesto');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(11, 'Código', 'code', 5, 'Código del centro de costo');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(12, 'Nombre', 'denomination', 5, 'Centro de costo');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(13, 'Código', 'code', 2, 'Código del cargo');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(14, 'Nombre', 'denomination', 2, 'Cargo');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(15, 'Centro', 'code', 4, 'Centro');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(16, 'Sucursal', 'denomination', 4, 'Sucursal');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(17, 'Código postal', 'zipcode', 4, 'Código postal');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(18, 'País', 'country_id', 4, 'País');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(19, 'Estado', 'state_id', 4, 'Estado');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(20, 'Municipio', 'city_id', 4, 'Municipio');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(21, 'Geocerca', 'geofence_distance', 4, 'Geocerca');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(22, 'Latitud', 'latitude', 4, 'Latitud');
INSERT INTO public.integration_email_columns (id, "label", "name", integration_email_entity_id, "header") VALUES(23, 'Longitud', 'longitude', 4, 'Longitud');
ALTER SEQUENCE public.integration_email_columns_id_seq RESTART 1000;

--platforms
INSERT INTO public.platforms (id, keyword, "name") VALUES(1, 'sap', 'SAP');
INSERT INTO public.platforms (id, keyword, "name") VALUES(2, 'mcf', 'MacroPay Financing');
ALTER SEQUENCE public.platforms_id_seq RESTART 1000;

-- MasterUserStatus
INSERT INTO public.master_user_status(id, name)
VALUES (1, 'active');
INSERT INTO public.master_user_status(id, name)
VALUES (2, 'inactive');
INSERT INTO public.master_user_status(id, name)
VALUES (3, 'locked');
INSERT INTO public.master_user_status(id, name)
VALUES (4, 'suspended');
ALTER SEQUENCE public.user_status_id_seq RESTART 1000;

-- MasterUserType
INSERT INTO public.master_user_types (id,active,description,keyword,"name")
VALUES (1,true,'Colaborador','CL','collaborator');
INSERT INTO public.master_user_types (id,active,description,keyword,"name")
VALUES (2,true,'Itsm','IT','itsm_tickets');
INSERT INTO public.master_user_types (id,active,description,keyword,"name")
VALUES (3,true,'Proveedor','PR','providers');
ALTER SEQUENCE public.master_user_types_id_seq RESTART 1000;

CREATE TABLE public.payroll_types (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

-- Role Status
INSERT INTO public.payroll_types(id, "name")
VALUES (1, 'Activo'),
       (2, 'Inactivo'),
       (3, 'Borrador');
ALTER SEQUENCE public.payroll_types_id_seq RESTART 4;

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

-- BillStatus
INSERT INTO public.bill_status (id, name) VALUES(1, 'Processed');
INSERT INTO public.bill_status (id, name) VALUES(2, 'Inprocess');
INSERT INTO public.bill_status (id, name) VALUES(3, 'Cancelled');
INSERT INTO public.bill_status (id, name) VALUES(4, 'Locked');
INSERT INTO public.bill_status (id, name) VALUES(5, 'Inactive');
ALTER SEQUENCE public.bill_status_id_seq RESTART 6;

-- BillTypes
INSERT INTO public.bill_type (id, name) VALUES(1, 'Entry');
INSERT INTO public.bill_type (id, name) VALUES(2, 'Output');
ALTER SEQUENCE public.bill_type_id_seq RESTART 3;

-- Provider
INSERT INTO public.providers (id, is_active, name, email, personal_id_type_id, personal_id) VALUES(1, true, 'Andina de Materiales', 'andina@macropay.mx', 1, 'XXXX123456');
ALTER SEQUENCE public.providers_id_seq RESTART 2;

-- Client
INSERT INTO public.clients (id, is_active, name, email, personal_id_type_id, personal_id) VALUES(1, true, 'Nelumbo Consultores', 'consultores@mnelumbo.co', 1, 'XXXX123456');
ALTER SEQUENCE public.clients_id_seq RESTART 2;

CREATE
EXTENSION IF NOT EXISTS unaccent;