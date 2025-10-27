package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String INPUT_CAR_NAMES_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_ROUND_MESSAGE = "시도할 횟수는 몇 회인가요?";
    private static final String NUMBER_FORMAT_ERROR_MESSAGE = "정수가 아닌 값은 입력할 수 없습니다.";

    public static String inputCarNames() {
        System.out.println(INPUT_CAR_NAMES_MESSAGE);
        return inputValue();
    }

    public static int inputRound() {
        System.out.println(INPUT_ROUND_MESSAGE);
        return inputNumberValue();
    }

    private static int inputNumberValue() {
        try {
            return Integer.parseInt(inputValue());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(NUMBER_FORMAT_ERROR_MESSAGE);
        }
    }

    private static String inputValue() {
        return Console.readLine();
    }
}
