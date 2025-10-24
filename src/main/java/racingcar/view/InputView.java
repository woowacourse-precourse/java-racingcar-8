package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public static final String GET_CAR_NAMES_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    public static final String GET_TRYING_COUNT_MESSAGE = "시도할 횟수는 몇 회인가요?";

    public static String inputCarNames() {
        System.out.println(InputView.GET_CAR_NAMES_MESSAGE);
        return Console.readLine();
    }

    public static int inputTryingCount() {
        System.out.println(GET_TRYING_COUNT_MESSAGE);
        return parseToInt(Console.readLine());
    }

    private static int parseToInt(String input) {
        try {
            return validate(Integer.parseInt(input));
        } catch(NumberFormatException exception) {
            throw new IllegalArgumentException();
        }
    }

    private static int validate(int input) {
        if (input < 0) {
            throw new IllegalArgumentException();
        }
        return input;
    }
}
