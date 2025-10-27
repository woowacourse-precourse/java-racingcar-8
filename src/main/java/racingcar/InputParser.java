package racingcar;

import java.util.HashSet;
import java.util.Set;

public class InputParser {
    public String[] parseCarNames(String input) {
        validateInput(input);

        String[] names = parse(input);

        validateNames(names);

        return names;
    }

    private void validateNames(String[] names) {
        if(names.length<2){
            throw new IllegalArgumentException("자동차가 하나 뿐입니다.");
        }
        Set<String> uniqueNames = new HashSet<>();
        for (String name : names) {
            validateNames(name);
            name = name.toLowerCase();
            if (!uniqueNames.add(name)) {
                throw new IllegalArgumentException("자동차 이름이 중복되었습니다");
            }
        }
    }

    private static String[] parse(String input) {
        return input.split(",");
    }

    private static void validateInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다");
        }
        if (!input.contains(",")) {
            throw new IllegalArgumentException("자동차 이름은 쉼표(,)로 구분해야 합니다");
        }
        if (input.startsWith(",")) {
            throw new IllegalArgumentException("자동차 이름은 쉼표(,)로 시작할 수 없습니다");
        }
        if (input.endsWith(",")) {
            throw new IllegalArgumentException("자동차 이름은 쉼표(,)로 끝날 수 없습니다");
        }
    }

    private void validateNames(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException("이름이 5글자 초과 되었습니다");
        }
    }
}
