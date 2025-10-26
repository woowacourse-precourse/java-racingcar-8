package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
    private static final String CAR_NAMES_INPUT_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String TRIAL_COUNT_INPUT_MESSAGE = "시도할 횟수는 몇 회인가요?";
    private static final int MAX_CAR_NAME_LENGTH = 5;

    public static List<String> readCarNames() {
        System.out.println(CAR_NAMES_INPUT_MESSAGE);

        String input = Console.readLine();
        validateCarNamesInput(input);

        return Arrays.stream(input.split(","))
            .map(String::trim)
            .collect(Collectors.toList());
    }

    private static void validateCarNamesInput(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 공백이 될 수 없습니다.");
        }

        String[] names = input.split(",");
        if (names.length == 0) {
            throw new IllegalArgumentException("자동차 이름은 최소 한 개 이상이어야 합니다.");
        }

        for (String name : names) {
            String trimmedName = name.trim();
            if (trimmedName.isEmpty() || trimmedName.length() > MAX_CAR_NAME_LENGTH) {
                throw new IllegalArgumentException("자동차 이름은 1자 이상 " + MAX_CAR_NAME_LENGTH + "자 이하여야 합니다.");
            }
        }
    }


    public static int readTrialCount() {
        System.out.println(TRIAL_COUNT_INPUT_MESSAGE);

        String input = Console.readLine();
        return validateAndParseTrialCount(input);
    }

    private static int validateAndParseTrialCount(String input) {
        try {
            int count = Integer.parseInt(input);
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}
