package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Validator {
    public static List<String> parseCarName(String carName){
        if (carName == null || carName.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지않음");
        }

        if (carName.endsWith(",")) {
            throw new IllegalArgumentException("자동차 이름에 쉼표(,)가 들어감");
        }

        List<String> names = Arrays.stream(carName.split(","))
                .map(String::trim)
                .collect(Collectors.toList());

        validateNoBlankNames(names);
        validateNoDuplicateNames(names);

        return names;
    }

    //자동차 이름내에 공백이 있는지 확인
    private static void validateNoBlankNames(List<String> Names) {
        for (String name : Names) {
            if (name.isBlank()) {
                throw new IllegalArgumentException("자동차 이름이 공백 ");
            }
        }
    }

    //자동차 이름내에 중복되는게 있는지 확인하는 함수
    private static void validateNoDuplicateNames(List<String> names) {
        long uniqueNameCount = names.stream().distinct().count();
        if (uniqueNameCount != names.size()) {
            throw new IllegalArgumentException("자동차 이름이 중복");
        }
    }

    public static int parseRoundCount(String input) {
        int rounds;
        try {
            rounds = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수 입력은 숫자이어야함");
        }

        if (rounds <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1이상");
        }

        return rounds;
    }
}
