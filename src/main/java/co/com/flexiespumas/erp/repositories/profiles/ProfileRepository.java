package co.com.flexiespumas.erp.repositories.profiles;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import co.com.flexiespumas.erp.entities.profiles.Profile;
import co.com.flexiespumas.erp.entities.user.Role;
import co.com.flexiespumas.erp.entities.user.Users;
import co.com.flexiespumas.erp.enums.utils.DateFormatEnum;
import co.com.flexiespumas.erp.objects.profiles.FilterProfile;
import co.com.flexiespumas.erp.projections.integrations.ProfileForEmailProjection;
import co.com.flexiespumas.erp.projections.integrations.ProfilesForRegisterInIntegrationProjection;
import co.com.flexiespumas.erp.projections.integrations.ProfilesListForRegisterInIntegration;
import co.com.flexiespumas.erp.request.syncservices.SimplyEntityRequest;
import co.com.flexiespumas.erp.request.syncservices.StoreSyncRequest;
import co.com.flexiespumas.erp.request.syncservices.WorkPosRequest;
import co.com.flexiespumas.erp.responses.integrations.ColumnTResponse;
import co.com.flexiespumas.erp.responses.objects.CostCenterResponse;
import co.com.flexiespumas.erp.responses.objects.StoreResponse;
import co.com.flexiespumas.erp.responses.objects.WorkPosCatResponse;
import co.com.flexiespumas.erp.responses.objects.WorkPositionResponse;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {

    @Query(value = "SELECT DISTINCT p.id FROM users u " +
            "right join profiles p ON u.id = p.user_id " +
            "left join group_assignments gp on gp.profile_id = p.id " +
            "left join groups g on g.id = gp.group_id " +
            "where " +
            "((upper(p.full_name) LIKE upper(coalesce('%'||cast(:search AS text)||'%', upper(p.full_name)))) "
            +
            "OR " +
            "(upper(p.gender) LIKE upper(coalesce('%'||cast(:search AS text)||'%', upper(p.gender)))))" +
            "and case when :groupIdSize = '0' then true else g.id in (:groupIds) end " +
            "and case when :excludeProfSize = '0' then true else p.id not in (:excludeProfIds) end " +
            "and u.is_superadmin = false", nativeQuery = true)
    Set<Long> findAllProfileIdsWithoutPaginationAndFilters(String search,
            int groupIdSize, Set<Long> groupIds,
            int excludeProfSize, Set<Long> excludeProfIds);

    Optional<Profile> findByUser(Users user);

    Optional<Profile> findByUser_UsernameCode(String usernameCode);

    List<Profile> findAllByProfileStatus_Id(Long profileStatusId);

    @Query(value = "SELECT DISTINCT p FROM Profile p " +
            "LEFT JOIN Users u ON p.user = u " +
            "WHERE (COALESCE(:search, '') = '') " +
            "AND ( " +
            ":#{#approvalManager} = p " +
            ") " +
            "AND p.profileStatus.id = 1L " +
            "AND :#{#profile} != p ")
    List<Profile> findProfileManagers(@Param("profile") Profile profile,
            @Param("approvalManager") Profile approvalManager,
            @Param("search") String search);

    @Query(value = "SELECT DISTINCT p FROM Profile p " +
            "LEFT JOIN Users u ON p.user = u " +
            "WHERE ((COALESCE(:#{#filterProfile.search}, '') = '' OR UPPER(p.fullName) LIKE UPPER(CONCAT('%', :#{#filterProfile.search}, '%'))) "
            +
            "OR (COALESCE(:#{#filterProfile.search}, '') = '' OR UPPER(u.usernameCode) LIKE UPPER(CONCAT('%', :#{#filterProfile.search}, '%')))) "
            +
            "AND :#{#filterProfile.statusId} is null or p.profileStatus.id in (:#{#filterProfile.statusId}) "
            +
            "AND (p.user is null or u.isSuperadmin)")
    Page<Profile> findAllProfileIdsWithPaginationAndFilters(FilterProfile filterProfile, Pageable pageable);

    @Query(value = """
        SELECT 
            DISTINCT p 
        FROM Profile p 
        LEFT JOIN Users u ON p.user = u 
        WHERE 
            ((COALESCE(:#{#filterProfile.search}, '') = '' OR 
            UPPER(p.fullName) LIKE UPPER(CONCAT('%', :#{#filterProfile.search}, '%'))  OR 
            UPPER(u.usernameCode) LIKE UPPER(CONCAT('%', :#{#filterProfile.search}, '%')))) 
            
            AND p.profileStatus.id = 1 

            AND p.user is not null
        """)
    Page<Profile> findAllProfileForEzIdWithPaginationAndFilters(
        FilterProfile filterProfile, 
        Pageable pageable);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "UPDATE profiles " +
            "SET authorization_object = cast(:permissionRole AS json) " +
            "WHERE id IN (select p2.id from profiles p2 " +
            "INNER JOIN profile_access pa ON p2.id = pa.profile_id " +
            "WHERE pa.role_id = :roleId)", nativeQuery = true)
    void updateAuthorizationObjectProfilesFromRole(@Param("roleId") Long roleId,
            @Param("permissionRole") String permissionRole);

    @Query(value = "SELECT DISTINCT p FROM Profile p " +
            "LEFT JOIN ProfileAccess pa ON p = pa.profile " +
            "WHERE pa.role = :role")
    List<Profile> findAllProfilesWithRole(Role role);

    @Transactional
    @Modifying
    @Query(value = "UPDATE Users u SET u.token = null, u.mobileToken = null " +
            "WHERE u IN (SELECT DISTINCT p.user FROM Profile p " +
            "WHERE p.id in :profileIds)")
    void logoutProfiles(Set<Long> profileIds);

    @Query(value = "SELECT " +
            "p.id, " +
            "p.first_name, " +
            "p.last_name, " +
            "p.field_values->>'Sexo', " +
            "p.field_values->>'Estado civil', " +
            "p.hired_date, " +
            "p.birthdate, " +
            "p.field_values->>'Email Personal', " +
            "p.phone_number, " +
            "p.work_position_category_code, " +
            "p.work_position_category_denomination, " +
            "p.cost_center_code, " +
            "p.cost_center_denomination, " +
            "p.work_position_code, " +
            "p.work_position_denomination, " +
            "p.store_code, " +
            "p.store_denomination, " +
            "p.field_values->>'store_zipcode', " +
            "p.field_values->>'store_country_name', " +
            "p.field_values->>'store_state_name', " +
            "p.field_values->>'store_city_name', " +
            "p.field_values->>'store_georefence_distance', " +
            "p.field_values->>'store_latitude', " +
            "p.field_values->>'store_longitude' " +
            "FROM profiles p " +
            "LEFT JOIN users u ON u.id = p.user_id " +
            "WHERE p.id in (:profileIds)", nativeQuery = true)
    List<Object[]> findProfilesByIdsForEmailQuery(List<Long> profileIds);

    default List<ProfileForEmailProjection> findProfilesByIdsForEmail(
        List<Long> profileIds, 
        List<ColumnTResponse> profileColumns,
        List<ColumnTResponse> workPosCatColumns, 
        List<ColumnTResponse> costCenterColumns,
        List<ColumnTResponse> workPositionColumns, 
        List<ColumnTResponse> storesColumns) {

        List<Object[]> result = this.findProfilesByIdsForEmailQuery(profileIds);

        SimpleDateFormat dateFormat = new SimpleDateFormat(DateFormatEnum.DD_MM_YYYY.getValue());

        return result.stream().map(array -> {
            ProfileForEmailProjection profile = new ProfileForEmailProjection();
            profile.setId((Long) array[0]);

            List<String> nameColumns = new ArrayList<>();
            List<String> valuesColumns = new ArrayList<>();

            processProfileColumns(
                profile, 
                profileColumns,
                array, 
                nameColumns,
                valuesColumns, 
                dateFormat);

            processCategoryColumns(
                workPosCatColumns,
                array, 
                nameColumns,
                valuesColumns, 
                9);

            processCategoryColumns(
                costCenterColumns,
                array, 
                nameColumns,
                valuesColumns, 
                11);

            processCategoryColumns(
                workPositionColumns,
                array, 
                nameColumns,
                valuesColumns, 
                13);

            processStoreColumns(
                storesColumns, 
                array,
                nameColumns, 
                valuesColumns);

            profile.setNameColumns(nameColumns);
            profile.setValueColumns(valuesColumns);

            return profile;
        }).toList();
    }

    private void processProfileColumns(
        ProfileForEmailProjection profile, List<ColumnTResponse> columns,
        Object[] array, List<String> nameColumns,
        List<String> valuesColumns, SimpleDateFormat dateFormat) {

        for (ColumnTResponse column : columns) {

            String columnName = column.getName();
            String label = column.getLabel();
            String value = null;

            switch (columnName) {
                case "first_name":
                    value = getStringValue(array[1]);
                    profile.setFirstName(value);
                    break;
                case "last_name":
                    value = getStringValue(array[2]);
                    profile.setFirstName(profile.getFirstName() + " " + value);
                    break;
                case "Sexo":
                    value = getStringValue(array[3], "-");
                    break;
                case "Estado civil":
                    value = getStringValue(array[4], "-");
                    break;
                case "hired_date":
                case "Fecha de nacimiento":
                    value = formatDate(array[columnName.equals("hired_date") ? 5 : 6], dateFormat);
                    break;
                case "email":
                    value = getStringValue(array[7], "-");
                    break;
                case "phone_number":
                    value = getStringValue(array[8], "-");
                    break;
                default:
                    break;
            }

            if (value != null) {
                nameColumns.add(label);
                valuesColumns.add(value);
            }
        }
    }

    private void processCategoryColumns(
        List<ColumnTResponse> columns,
        Object[] array, 
        List<String> nameColumns,
        List<String> valuesColumns, 
        int startIndex) {

        int index = startIndex;

        for (ColumnTResponse column : columns) {
            String value = getStringValue(array[index], "-");
            nameColumns.add(column.getHeader());
            valuesColumns.add(value);
            index++;
        }
    }

    private void processStoreColumns(
            List<ColumnTResponse> columns, Object[] array,
            List<String> nameColumns, List<String> valuesColumns) {

        int startIndex = 15; // Ajusta el índice inicial para las columnas de la sucursal
        for (ColumnTResponse column : columns) {
            String value = getStringValue(array[startIndex], "-");
            nameColumns.add(column.getHeader());
            valuesColumns.add(value);
            startIndex++;
        }
    }

    private String getStringValue(Object value) {
        return value != null ? value.toString() : "";
    }

    private String getStringValue(Object value, String defaultValue) {
        if (value == null) {
            return defaultValue;
        } else if (((String) value).isBlank()) {
            return defaultValue;
        } else {
            return value.toString();
        }
    }

    private String formatDate(Object value, SimpleDateFormat dateFormat) {
        return value != null ? dateFormat.format((Date) value) : "-";
    }

    @Query(value = "SELECT " +
            "u.username_code, " +
            "p.first_name, " +
            "p.middle_name, " +
            "p.last_name, " +
            "p.maiden_name, " +
            "p.field_values->'Sexo', " +
            "p.field_values->'Estado civil', " +
            "p.hired_date, " +
            "p.birthdate, " +
            "p.phone_number, " +
            "u.email, " +
            "p.work_position_code, " +
            "p.work_position_denomination, " +
            "p.work_position_category_code, " +
            "p.work_position_category_denomination, " +
            "p.cost_center_code, " +
            "p.cost_center_denomination, " +
            "p.store_code, " +
            "p.store_denomination, " +
            "p.field_values->>'store_zipcode', " +
            "p.field_values->>'store_georefence_distance', " +
            "p.field_values->>'store_latitude', " +
            "p.field_values->>'store_longitude', " +
            "p.field_values->>'store_country_name', " +
            "p.field_values->>'store_state_name', " +
            "p.field_values->>'store_city_name', " +
            "p.field_values->>'RFC', " +
            "p.field_values->>'CURP', " +
            "p.field_values->>'Dirección', " +
            "p.field_values->>'Calle 2', " +
            "p.field_values->>'Número', " +
            "p.field_values->>'Número Int', " +
            "p.field_values->>'Colonia', " +
            "p.field_values->>'Código postal', " +
            "p.vendor_group_code," +
            "p.field_values->>'bankNumber', " +
            "p.field_values->>'bankAccountClabe', " +
            "p.field_values->>'Lugar de Residencia', " +
            "p.full_name " +
            "FROM profiles p " +
            "LEFT JOIN users u ON u.id = p.user_id " +
            "WHERE p.id in (:profileIds)", nativeQuery = true)
    List<Object[]> findProfilesByIdsForRegisterInIntegrationQuery(List<Long> profileIds);

    default ProfilesListForRegisterInIntegration findProfilesByIdsForRegisterInIntegration(List<Long> profileIds) {
        List<Object[]> result = this.findProfilesByIdsForRegisterInIntegrationQuery(profileIds);

        ProfilesListForRegisterInIntegration profiles = new ProfilesListForRegisterInIntegration();
        profiles.setProfiles(result.stream().map(this::mapToProfile).toList());

        return profiles;
    }

    private ProfilesForRegisterInIntegrationProjection mapToProfile(Object[] array) {
        ProfilesForRegisterInIntegrationProjection profile = new ProfilesForRegisterInIntegrationProjection();

        profile.setHrId(cleanStringTypeString(array[0]));
        profile.setClave("0000" + cleanStringTypeString(array[0]));
        profile.setFirstName(cleanStringTypeString(array[1]));
        profile.setMiddleName(cleanStringTypeString(array[2]));
        profile.setLastName(cleanStringTypeString(array[3]));
        profile.setMaidenName(cleanStringTypeString(array[4]));
        profile.setGender(cleanStringTypeString(array[5]));
        profile.setCivilStatus(cleanStringTypeString(array[6]));
        profile.setHiredDate(formatDate(array[7]));
        profile.setBirthDate(formatDate(array[8]));
        profile.setPhoneNumber(quitarPrefijoPais(removeWhiteSpaces(cleanStringTypeString(array[9]))));
        profile.setEmail(cleanStringTypeString(array[10]));

        profile.setWorkPosition(createWorkPosition(array));
        profile.setRfc(cleanStringTypeString(array[26]));
        profile.setCurp(cleanStringTypeString(array[27]));
        profile.setCalle(cleanStringTypeString(array[28]));
        profile.setCalle2(cleanStringTypeString(array[29]));
        profile.setNumero(cleanStringTypeString(array[30]));
        profile.setNumeroInt(cleanStringTypeString(array[31]));
        profile.setColonia(cleanStringTypeString(array[32]));
        profile.setZip_code(cleanStringTypeString(array[33]));
        profile.setGrupoVendedor(cleanStringTypeString(array[34]));
        // profile.setBanckKey(cleanStringTypeString(array[35]));
        profile.setAccountNumber(cleanStringTypeString(array[36]));

        profile.setResidence(parseResidence(array[37]));
        profile.setPassword(generateRandomPassword());
        profile.setAccountHolder(cleanStringTypeString(array[38]));
        profile.setCodeBanxico("");

        return profile;
    }

    private String quitarPrefijoPais(String numero) {
        if (numero.isBlank()) {
            return "";
        }

        if (numero.startsWith("+") && numero.length() > 3) {
            return numero.substring(3);
        }

        return numero;
    }

    private String removeWhiteSpaces(String text) {
        return text.replaceAll("\\s+", "");
    }

    private String cleanString(Object value) {
        return value == null ? null : ((String) value).replace("\"", "");
    }
    
    private String cleanStringTypeString(Object value) {

        if (value == null || ((String) value).isBlank()) {
            return "";
        }

        return  ((String) value).replace("\"", "");
    }

    private String formatDate(Object date) {
        return date == null ? null : ((Date) date).toLocalDate().toString();
    }

    private WorkPositionResponse createWorkPosition(Object[] array) {
        WorkPositionResponse workPosition = new WorkPositionResponse((String) array[11], (String) array[12]);
        workPosition.setWorkPositionCategory(new WorkPosCatResponse((String) array[13], (String) array[14]));
        workPosition.setCostCenter(new CostCenterResponse((String) array[15], (String) array[16]));
        workPosition.setStore(createStore(array));
        return workPosition;
    }

    private StoreResponse createStore(Object[] array) {
        StoreResponse store = new StoreResponse(
                (String) array[17], 
                (String) array[18], 
                ((String)array[19]).isBlank() ? null : (String) array[19],
                ((String)array[20]).isBlank() ? null : Long.valueOf(((String) array[20])),
                ((String)array[21]).isBlank() ? null : Double.valueOf(((String) array[21])),
                ((String)array[22]).isBlank() ? null : Double.valueOf(((String) array[22])));
        store.setCountry(createLocation("name", (String) array[23]));
        store.setState(createLocation("name", (String) array[24]));
        store.setCity(createLocation("name", (String) array[25]));
        return store;
    }

    private Map<String, String> createLocation(String key, String value) {
        Map<String, String> location = new HashMap<>();
        location.put(key, value);
        return location;
    }

    private Map<String, Object> parseResidence(Object residencia) {
        if (residencia == null) return new HashMap<>();

        Pattern pattern = Pattern.compile("name=([^,}]+)");
        Matcher matcher = pattern.matcher((String) residencia);

        List<String> names = new ArrayList<>();
        while (matcher.find()) {
            names.add(matcher.group(1));
        }
        
        pattern = Pattern.compile("acronym=([^,}]+)");
        matcher = pattern.matcher((String) residencia);

        List<String> acronym = new ArrayList<>();
        while (matcher.find()) {
            acronym.add(matcher.group(1));
        }

        Map<String, Object> residence = new HashMap<>();
        residence.put("country", createLocation("name", !names.isEmpty() ? names.get(0) : ""));
        residence.put("state", createLocation("name", names.size()>=2 ? names.get(1) : ""));
        residence.put("city", createLocation("name", names.get(2)));
        return residence;
    }

    private String generateRandomPassword() {
        return String.format("%06d", new Random().nextInt(1000000));
    }

    @Query("""
            SELECT DISTINCT p FROM Profile p
            WHERE p.profileStatus.id = 1L
            AND p.user.usernameCode IN :usernameCodes
            """)
    List<Profile> findAllByUsernameCodes(@Param("usernameCodes") List<String> usernameCodes);

    @Query(value = """
        SELECT * FROM profiles p
        WHERE (:groupId IS NULL OR CAST(:groupId AS TEXT) = ANY(SELECT jsonb_array_elements_text(group_ids)))
          AND (:storeId IS NULL OR p.store_id = :storeId)
          AND (:compCategoryId IS NULL OR p.work_position_category_id = :compCategoryId)
          AND (:geographicStructureIds IS NULL OR CONCAT(p.work_position_geographic_structure,',') LIKE CONCAT(CONCAT(:geographicStructureIds,','), '%'))
          AND (:organizativeStructureIds IS NULL OR CONCAT(p.work_position_organizational_structure,',') LIKE CONCAT(CONCAT(:organizativeStructureIds,','), '%'))
          AND (:profileId IS NULL OR p.id = :profileId)
          AND (:approvalManager IS NOT TRUE OR
               EXISTS (SELECT 1 FROM profiles p2 WHERE p2.approval_manager_profile_id = p.id))
    """, nativeQuery = true)
    List<Profile> findByAudience(@Param("geographicStructureIds") String geographicStructureIds,
                                 @Param("organizativeStructureIds") String organizativeStructureIds,
                                 @Param("storeId") Long storeId,
                                 @Param("compCategoryId") Long compCategoryId,
                                 @Param("groupId") Long groupId,
                                 @Param("profileId") Long profileId,
                                 @Param("approvalManager") Boolean approvalManager);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE Profile p
            SET p.workPositionId = :#{#workPosition.id},
            p.workPositionCode = :#{#workPosition.code},
            p.workPositionDenomination = :#{#workPosition.denomination},
            p.workCenter = :#{#workPosition.workCenter},
            p.workPosApprobalManagerId = :#{#workPosition.approvalManagerId},
            p.geographyStructIds = :geographyStructIds,
            p.geographyStructNames = :geographyStructNames,
            p.organizativeStructIds = :organizativeStructIds,
            p.organizativeStructNames = :organizativeStructNames,
            p.workPosCostCenterId = :#{#workPosCostCenter.id},
            p.workPosCostCenterCode = :#{#workPosCostCenter.code},
            p.workPosCostCenterDenomination = :#{#workPosCostCenter.denomination}
            WHERE p.id IN (:profileIds)""")
    void updateWorkPositionForProfiles(@Param("workPosition") WorkPosRequest workPosition,
                                       @Param("profileIds") List<Long> profileIds,
                                       @Param("geographyStructIds") String geographyStructIds,
                                       @Param("geographyStructNames") String geographyStructNames,
                                       @Param("organizativeStructIds") String organizativeStructIds,
                                       @Param("organizativeStructNames") String organizativeStructNames,
                                       @Param("workPosCostCenter") SimplyEntityRequest workPosCostCenter);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE Profile p
            SET p.compTabId = :#{#compTab.id},
            p.compTabCode = :#{#compTab.code},
            p.compTabDenomination = :#{#compTab.denomination}
            WHERE (
               (:validEmptyList = true AND p.compTabId = :#{#compTab.id})
                OR (:validEmptyList = false AND p.id IN (:profileIds))
            )""")
    void updateCompTabForProfiles(@Param("compTab") SimplyEntityRequest compTab,
                                  @Param("profileIds") List<Long> profileIds,
                                  @Param("validEmptyList") boolean validEmptyList);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE Profile p
            SET p.compCategoryId = :#{#compCategory.id},
            p.compCategoryCode = :#{#compCategory.code},
            p.compCategoryDenomination = :#{#compCategory.denomination}
            WHERE (
               (:validEmptyList = true AND p.compCategoryId = :#{#compCategory.id})
                OR (:validEmptyList = false AND p.id IN (:profileIds))
            )""")
    void updateCompCategoryForProfiles(@Param("compCategory") SimplyEntityRequest compCategory,
                                       @Param("profileIds") List<Long> profileIds,
                                       @Param("validEmptyList") boolean validEmptyList);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE Profile p
            SET p.workPositionCategoryId = :#{#workPosCategory.id},
            p.workPositionCategoryCode = :#{#workPosCategory.code},
            p.workPositionCategoryDenomination = :#{#workPosCategory.denomination}
            WHERE (
               (:validEmptyList = true AND p.workPositionCategoryId = :#{#workPosCategory.id})
                OR (:validEmptyList = false AND p.id IN (:profileIds))
            )""")
    void updateWorkPosCategoryForProfiles(@Param("workPosCategory") SimplyEntityRequest workPosCategory,
                                          @Param("profileIds") List<Long> profileIds,
                                          @Param("validEmptyList") boolean validEmptyList);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE Profile p
            SET p.storeId = :#{#store.id},
            p.storeCode = :#{#store.code},
            p.storeDenomination = :#{#store.denomination},
            p.storeCostCenterId = :#{#storeCostCenter.id},
            p.storeCostCenterCode = :#{#storeCostCenter.code},
            p.storeCostCenterDenomination = :#{#storeCostCenter.denomination}
            WHERE p.id IN (:profileIds)""")
    void updateStoreForProfiles(@Param("profileIds") List<Long> profileIds,
                                @Param("store") StoreSyncRequest store,
                                @Param("storeCostCenter") SimplyEntityRequest storeCostCenter);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE profile
                    SET
                        store_cost_center_code = CASE
                            WHEN store_cost_center_id = :#{#costCenter.id} THEN :#{#costCenter.code}
                            ELSE store_cost_center_code
                        END,
                        store_cost_center_denomination = CASE
                            WHEN store_cost_center_id = :#{#costCenter.id} THEN :#{#costCenter.denomination}
                            ELSE store_cost_center_denomination
                        END,
                        work_pos_cost_center_code = CASE
                            WHEN work_pos_cost_center_id = :#{#costCenter.id} THEN :#{#costCenter.code}
                            ELSE work_pos_cost_center_code
                        END,
                        work_pos_cost_center_denomination = CASE
                            WHEN work_pos_cost_center_id = :#{#costCenter.id} THEN :#{#costCenter.denomination}
                            ELSE work_pos_cost_center_denomination
                        END
            """, nativeQuery = true)
    void updateCostCenterForProfiles(@Param("costCenter") SimplyEntityRequest costCenter);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE Profile p
            SET p.approvalManagerProfile = :approvalManager where p.id IN (:profilesId)""")
    void updateApprovalManagerByMasterProfileId(Profile approvalManager, Set<Long> profilesId);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE Profile p
            SET p.humanCapitalManager = :humanCapitalManager where p.id IN (:profilesId)""")
    void updateHumanCapitalManagerByMasterProfileId(Profile humanCapitalManager, Set<Long> profilesId);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE profiles
            SET group_ids =
                CASE
                    WHEN group_ids IS NOT NULL AND NOT group_ids @> to_jsonb(:groupId) THEN group_ids || to_jsonb(:groupId)
                    WHEN group_ids IS NULL THEN jsonb_build_array(:groupId)
                    ELSE group_ids
                END
            WHERE id IN (:profileIds)
            """, nativeQuery = true)
    void assignGroupForProfiles(@Param("groupId") Long groupId,
                                @Param("profileIds") List<Long> profileIds);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE profiles
            SET group_ids =
                (
                SELECT jsonb_agg(elem)
                FROM jsonb_array_elements(group_ids) AS elem
                WHERE elem != to_jsonb(:groupId)
                )
            WHERE group_ids @> to_jsonb(:groupId)::jsonb
            """, nativeQuery = true)
    void unassignGroupForProfiles(@Param("groupId") Long groupId);

    @Transactional
    @Modifying
    @Query(value = """
            UPDATE profiles
            SET group_ids =
                (
                SELECT jsonb_agg(elem)
                FROM jsonb_array_elements(group_ids) AS elem
                WHERE elem != to_jsonb(:groupId)
                )
            WHERE group_ids @> to_jsonb(:groupId)::jsonb
            AND id IN (:deletedProfileIds)
            """, nativeQuery = true)
    void unassignGroupForProfilesList(@Param("groupId") Long groupId,
                                      @Param("deletedProfileIds") List<Long> deletedProfileIds);
}