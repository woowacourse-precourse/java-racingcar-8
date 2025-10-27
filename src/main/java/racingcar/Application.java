package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

public class Application {

    public static final String MSG_READ_CAR_NAMES = "경주하는 자동차 이름을 입력하세요 (,) 기준으로 구분합니다.";
    public static final String MSG_READ_ROUND_COUNT = " 시도할 횟수를 입력하세요.";

    public static final int MAX_NAME_LENGTH = 5;
    public static final int MIN_ROUND_COUNT = 1;

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String[] carNames = readCarNames();
        validateCarNames(carNames);
        int roundCount = readRoundCount();
    }

    private static String[] readCarNames() {
        System.out.println(MSG_READ_CAR_NAMES);
        String input = Console.readLine();
        String[] names = input.split(",");

        if (names.length == 0 || names.length == 1 && names[0].trim().isEmpty()) {
            throw new IllegalArgumentException(MSG_READ_CAR_NAMES);
        }
        return names;
    }
    private static int readRoundCount() {
        System.out.println(MSG_READ_ROUND_COUNT);
        String input = Console.readLine();
        validateRoundCountIsNumeric(input);
        int roundCount = Integer.parseInt(input);
        validateRoundCountRange(roundCount);
        return roundCount;
    }

    private static void validateCarNames(String[] carNames) {
        for (String name : carNames) {
            validateSingleCarName(name.trim());        }
    }
    private static void validateSingleCarName(String name) {
        if (name.isEmpty() || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하만 가능합니다.");
        }
    }

    private static void validateRoundCountIsNumeric(String input) {
        try {
            Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
    private static void validateRoundCountRange(int roundCount) {
        if (roundCount < MIN_ROUND_COUNT) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}