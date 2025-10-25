package racingcar.view.validator;

import java.util.Arrays;
import java.util.List;
import racingcar.util.StringUtil;

public class InputValidator {

    public List<String> validateCarNames(String input) {
        if (!StringUtil.hasText(input)) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }

        List<String> names = Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .toList();

        if (names.size() < 2) {
            throw new IllegalArgumentException("최소 2대 이상의 자동차를 입력해야 합니다.");
        }

        if (names.stream().distinct().count() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }

        if (names.stream().anyMatch(name -> name.length() > 5)) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }

        return names;
    }

    public int validateTryCount(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }

        try {
            int count = Integer.parseInt(input);
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("입력한 숫자가 너무 큽니다.");
        }
    }
}
