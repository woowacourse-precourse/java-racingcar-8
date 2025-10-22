package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public static final String RACING_GAME_START_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    public static final String TRIAL_COUNT_MESSAGE = "시도할 횟수는 몇 회인가요?";

    public static String readCarNames() {
        System.out.println(RACING_GAME_START_MESSAGE);
        return Console.readLine();
    }

    public static Integer getTrialCount() throws IllegalArgumentException {
        System.out.println(TRIAL_COUNT_MESSAGE);
        String numberString = Console.readLine();
        return Integer.parseInt(numberString);
    }

}
