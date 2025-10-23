package racingcar;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Validators {

    private static final Pattern NAME_PATTERN = Pattern.compile("^\\S{1,5}$");

    public static List<String> parseAndValidateNames(String carNames) {
        checkInputNotNull(carNames);

        List<String> tokens = Arrays.stream(carNames.split(",", -1))
                .map(String::trim)
                .toList();

        if (tokens.isEmpty()) {
            badInput();
        }

        return validateNameDuplication(tokens);

    }

    private static List<String> validateNameDuplication(List<String> tokens) {
        Set<String> names=new LinkedHashSet<>();
        for (String token : tokens) {
            validateNamePattern(token);
            if(!names.add(token)){
                badInput();
            }
        }
        return List.copyOf(names);
    }

    private static void validateNamePattern(String t) {
        if (!NAME_PATTERN.matcher(t).matches()) {
            badInput();
        }
    }

    private static void checkInputNotNull(String input){
        if(input == null){
            badInput();
        }
    }

    private static void badInput() {
        throw new IllegalArgumentException("잘못된 입력입니다.");
    }
}
