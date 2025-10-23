package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InputView {
    private static final String CAR_NAMES_INPUT_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String RACING_COUNT_INPUT_MESSAGE = "시도할 횟수는 몇 회인가요?";
    private static final String DELIMITER = ",";
    private static final int MIN_RACING_COUNT = 1;

    public List<String> readCarNames() {
        System.out.println(CAR_NAMES_INPUT_MESSAGE);
        String input = Console.readLine();
        return parseAndValidateCarNames(input);
    }

    private List<String> parseAndValidateCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해주세요.");
        }

        List<String> names = Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .toList();

        validateDuplicateNames(names);
        return names;
    }

    private void validateDuplicateNames(List<String> names) {
        Set<String> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
        }
    }

    public int readRacingCount() {
        System.out.println(RACING_COUNT_INPUT_MESSAGE);
        String input = Console.readLine();
        return parseAndValidateRacingCount(input);
    }

    private int parseAndValidateRacingCount(String input) {
        try {
            int count = Integer.parseInt(input.trim());
            validateRacingCount(count);
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }

    private void validateRacingCount(int count) {
        if (count < MIN_RACING_COUNT) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
