package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    private static final String PROMPT_CAR_NAMES_INPUT = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String PROMPT_RACING_ROUND_INPUT = "시도할 횟수는 몇 회인가요?";

    public static String readCarNames() {
        System.out.println(PROMPT_CAR_NAMES_INPUT);
        return Console.readLine();
    }

    public static Integer readRacingRound() {
        System.out.println(PROMPT_RACING_ROUND_INPUT);

        try {
            return Integer.parseInt(Console.readLine());
        } catch (final NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력할 수 있습니다.");
        }
    }
}
