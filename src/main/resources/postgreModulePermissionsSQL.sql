-- Roles
INSERT INTO public.roles(id, name, is_active)
VALUES (1, 'SuperAdmin', true);
INSERT INTO public.roles(id, name, is_active)
VALUES (2, 'Admin', true);
INSERT INTO public.roles(id, name, is_active)
VALUES (3, 'Schedule', true);
INSERT INTO public.roles(id, name, is_active)
VALUES (4, 'Migration', true);
INSERT INTO public.roles(id, name, is_active)
VALUES (5, 'Debtors', true);
INSERT INTO public.roles(id, name, is_active)
VALUES (6, 'vcp', true);
INSERT INTO public.roles(id, name, is_active)
VALUES (7, 'bonuses', true);
INSERT INTO public.roles(id, name, is_active)
VALUES (8, 'test', true);
insert into public.roles(id, name, is_active)
values (9, 'vcp', true);
insert into public.roles(id, name, is_active)
values (10, 'SuperAdministrador', true);
insert into public.roles(id, name, is_active)
values (11, 'Contrataciones', true);
insert into public.roles(id, name, is_active)
values (12, 'Nóminas', true);
insert into public.roles(id, name, is_active)
values (13, 'Compensaciones', true);
insert into public.roles(id, name, is_active)
values (14, 'Jefe Inmediato', true);
insert into public.roles(id, name, is_active)
values (15, 'Incidencias', true);
ALTER SEQUENCE public.roles_id_seq RESTART 16;

-- PermissionTypes
INSERT INTO public.permission_types(id, name)
VALUES (1, 'read');
INSERT INTO public.permission_types(id, name)
VALUES (2, 'create');
INSERT INTO public.permission_types(id, name)
VALUES (3, 'update');
INSERT INTO public.permission_types(id, name)
VALUES (4, 'delete');
INSERT INTO public.permission_types(id, name)
VALUES (5, 'download');
INSERT INTO public.permission_types(id, name)
VALUES (6, 'assign_work_period');
INSERT INTO public.permission_types(id, name)
VALUES (7, 'menu_access');
INSERT INTO public.permission_types(id, name)
VALUES (8, 'notifications');
INSERT INTO public.permission_types(id, name)
VALUES (9, 'organization_chart');
INSERT INTO public.permission_types(id, name)
VALUES (10, 'taxes');
INSERT INTO public.permission_types(id, name)
VALUES (11, 'authorize');
ALTER SEQUENCE public.permission_types_id_seq RESTART 12;

-- Modules
INSERT INTO public.modules(id, is_active, name)
VALUES (1, true, 'users');
INSERT INTO public.modules(id, is_active, name)
VALUES (2, true, 'roles');
INSERT INTO public.modules(id, is_active, name)
VALUES (3, true, 'user_groups');
INSERT INTO public.modules(id, is_active, name)
VALUES (4, true, 'assign_groups');
INSERT INTO public.modules(id, is_active, name)
VALUES (5, true, 'work_periods');
INSERT INTO public.modules(id, is_active, name)
VALUES (6, true, 'solicitation_catalogs');
INSERT INTO public.modules(id, is_active, name)
VALUES (7, true, 'catalogs');
INSERT INTO public.modules(id, is_active, name)
VALUES (8, true, 'settings');
INSERT INTO public.modules(id, is_active, name)
VALUES (9, true, 'event_dates');
INSERT INTO public.modules(id, is_active, name)
VALUES (10, true, 'org_entities');
INSERT INTO public.modules(id, is_active, name)
VALUES (11, true, 'org_entities_relationships');
INSERT INTO public.modules(id, is_active, name)
VALUES (12, true, 'cost_centers');
INSERT INTO public.modules(id, is_active, name)
VALUES (13, true, 'compensations_tabs');
INSERT INTO public.modules(id, is_active, name)
VALUES (14, true, 'stores');
INSERT INTO public.modules(id, is_active, name)
VALUES (15, true, 'compensation_categories');
INSERT INTO public.modules(id, is_active, name)
VALUES (16, true, 'work_positions');
INSERT INTO public.modules(id, is_active, name)
VALUES (17, true, 'work_position_categories');
INSERT INTO public.modules(id, is_active, name)
VALUES (18, true, 'profile_sections');
INSERT INTO public.modules(id, is_active, name)
VALUES (19, true, 'solicitation_profiles');
INSERT INTO public.modules(id, is_active, name)
VALUES (20, true, 'profile_directories');
INSERT INTO public.modules(id, is_active, name)
VALUES (21, true, 'migration');
INSERT INTO public.modules(id, is_active, name)
VALUES (22, true, 'debtors');
INSERT INTO public.modules(id, is_active, name)
VALUES (23, true, 'worked_holidays');
INSERT INTO public.modules(id, is_active, name)
VALUES (24, true, 'worked_days_off');
INSERT INTO public.modules(id, is_active, name)
VALUES (25, true, 'bonuses');
INSERT INTO public.modules(id, is_active, name)
VALUES (26, true, 'payroll');
INSERT INTO public.modules(id, is_active, name)
VALUES (27, true, 'id_standardization');
INSERT INTO public.modules(id, is_active, name)
VALUES (28, true, 'organization_chart');
INSERT INTO public.modules(id, is_active, name)
VALUES (29, true, 'vcp');
INSERT INTO public.modules(id, is_active, name)
VALUES (30, true, 'work_process');
insert into public.modules(id, name, is_active)
values (31, 'users_draft', true);
ALTER SEQUENCE public.modules_id_seq RESTART 1000;

--ModulePermissionTypes

-- Permissions

-- User --(SuperAdminPAss)cpHumanoSuper123@--(TestsPass)cpTest@Pass0--
INSERT INTO public.users(id, email, password, is_superadmin, user_status_id, username_code, settings_id, personal_id_type_id)
VALUES (1, 'superadmin@macropay.mx', '$2a$10$hiIiItvf0YArz8ejbJJg4.T80lgSIDPaiwJAeEBCKOuZMhjQuVhzi', true, 1,'000001', 1, 1);
ALTER SEQUENCE public.users_id_seq RESTART 2;

-- Profiles
INSERT INTO public.profiles(id, user_id, first_name, last_name, full_name, profile_status_id, authorization_object)
VALUES (1, 1, 'SuperAdmin', 'SuperAdmin', 'SuperAdmin', 1,
        '{"modules":[{"moduleName":"users","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"roles","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"user_groups","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"work_periods","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"solicitation_catalogs","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"catalogs","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"settings","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"event_dates","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"org_entities","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"org_entities_relationships","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"cost_centers","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"compensations_tabs","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"stores","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"compensation_categories","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"work_positions","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"work_position_categories","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"profile_sections","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"solicitation_profiles","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"profile_directories","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"migration","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"debtors","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"worked_holidays","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"worked_days_off","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"bonuses","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"payroll","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"id_standardization","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"organization_chart","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"vcp","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"work_process","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"users_draft","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"model_names","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"payroll_provider","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"payroll_layout","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"periods","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"assets","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"debts","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"payments","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"dahboard_approval_manager","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"dashboard_ti","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"dashboard_fleet","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"dashboard_shortages","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"dashboard_payroll","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"dashboard_cxc","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"reports","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"audiences","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"group_solicitation_settings","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"linked_lists","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"incident_catalogues","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"authorization_groups","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]},{"moduleName":"debtors_configurations","permissionsTypes":["read","create","update","delete","download","assign_work_period","menu_access","notifications","organization_chart","taxes","authorize","assign_groups","configuration"]}]}');
ALTER SEQUENCE public.profiles_id_seq RESTART 2;

-- ProfileAcess
INSERT INTO public.profile_access(id, profile_id, role_id)
VALUES (1, 1, 11);
ALTER SEQUENCE public.profile_access_id_seq RESTART 2;

CREATE
EXTENSION IF NOT EXISTS unaccent;

-- MasterUser
INSERT INTO public.master_users(id, username_code, email, password,
                                master_user_type_id, is_superadmin,
                                authorization_object, user_status_id)
VALUES (1, 'IT000001', 'itsmdev@nelumbo.com', '$2a$10$MQ5W04EZ/zt5py9DPGqQROzroVy59.rJUzOgwL/dPehCmASggn5Qm',
        2, true,
        '{"modules":[{"moduleName":"users","permissionsTypes":["read"]}]}', 1);
ALTER SEQUENCE public.master_users_id_seq RESTART 2;


