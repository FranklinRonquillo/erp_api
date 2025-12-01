package co.com.flexiespumas.erp.services.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import co.com.flexiespumas.erp.entities.masterusers.MasterUserType;
import co.com.flexiespumas.erp.request.utils.FilterRequest;


import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class UtilStaticService {

    private static final SecureRandom RANDOM = new SecureRandom();

    public static String generateUserNameCode(Long userId, MasterUserType masterUserType) {
        String prefix = masterUserType != null ? masterUserType.getKeyword() : "";
        StringBuilder usernameCode = new StringBuilder(String.valueOf(userId));
        while (usernameCode.length() < 6) {
            usernameCode.insert(0, "0");
        }
        return prefix + usernameCode;
    }

    public static String generateRandomAccessPassword(int size) {
        String upperCaseLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerCaseLetters = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String specialCharacters = "#?!@$%^&*-";
        StringBuilder sb = new StringBuilder(size);

        // Generate each type of character for 1/4 of the password size
        for (int i = 0; i < size / 4; i++) {
            sb.append(upperCaseLetters.charAt(RANDOM.nextInt(upperCaseLetters.length())));
            sb.append(lowerCaseLetters.charAt(RANDOM.nextInt(lowerCaseLetters.length())));
            sb.append(numbers.charAt(RANDOM.nextInt(numbers.length())));
            sb.append(specialCharacters.charAt(RANDOM.nextInt(specialCharacters.length())));
        }

        // If size is not a multiple of 4, fill remaining characters with a random type
        for (int i = 0; i < size % 4; i++) {
            int randomIndex = RANDOM.nextInt(4);
            switch (randomIndex) {
                case 0:
                    sb.append(upperCaseLetters.charAt(RANDOM.nextInt(upperCaseLetters.length())));
                    break;
                case 1:
                    sb.append(lowerCaseLetters.charAt(RANDOM.nextInt(lowerCaseLetters.length())));
                    break;
                case 2:
                    sb.append(numbers.charAt(RANDOM.nextInt(numbers.length())));
                    break;
                default:
                    sb.append(specialCharacters.charAt(RANDOM.nextInt(specialCharacters.length())));
                    break;
            }
        }

        // Convert StringBuilder to a character array to shuffle the characters
        char[] passwordArray = sb.toString().toCharArray();
        for (int i = 0; i < passwordArray.length; i++) {
            int randomIndex = RANDOM.nextInt(passwordArray.length);
            char temp = passwordArray[i];
            passwordArray[i] = passwordArray[randomIndex];
            passwordArray[randomIndex] = temp;
        }

        // Convert the character array back to a string and return it
        return new String(passwordArray);
    }

    public static Map<String, Object> fillParamsEmailActivation(String username, String password) {
        Map<String, Object> templateModel = new HashMap<>();
        templateModel.put("username", username);
        templateModel.put("password", password);
        return templateModel;
    }

    public static Pageable createPageAndSort(FilterRequest filterRequest) {
        filterRequest.setPage((filterRequest.getPage()) > 0 ? filterRequest.getPage() - 1 : filterRequest.getPage());
        Pageable pageable;
        if (filterRequest.getColumn() == null || filterRequest.getColumn().isEmpty()) {
            pageable = PageRequest.of(filterRequest.getPage(), filterRequest.getSize());
        } else {
            pageable = PageRequest.of(filterRequest.getPage(), filterRequest.getSize(),
                    createSort(filterRequest.getOrder(), filterRequest.getColumn()));
        }
        return pageable;
    }

    private static Sort createSort(String order, String column) {
        if ("desc".equalsIgnoreCase(order)) {
            return Sort.by(Sort.Direction.DESC, column);
        } else {
            return Sort.by(Sort.Direction.ASC, column);
        }
    }

    public static String replaceColumnNameForRoleDashboard(String column) {
        return switch (column) {
            case "roleName", "updatedAt", "usersCount" -> column;
            case "tags" -> "t.tagsConcat";
            case "status" -> "statusName";
            default -> "id";
        };
    }

    public static String convertListToString(List<Long> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
    }
}
