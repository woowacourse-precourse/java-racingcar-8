package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.validator.NumberValidator;
import racingcar.validator.StringValidator;

import static racingcar.exception.RacingcarException.NOT_POSITIVE_NUMBER;

/**
 * 사용자 입력을 처리하는 뷰이다.
 */
public class InputView {

    public static final String CAR_NAME_INPUT =
            "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    public static final String ROUND_INPUT =
            "시도할 횟수는 몇 회인가요?";

    private static final int MIN_ROUND_VALUE = 0;

    /**
     * 경주할 자동차 이름을 입력받는다.
     *
     * @return 사용자가 입력한 문자열
     */
    public String readCarNames() {
        System.out.println(CAR_NAME_INPUT);

        String input = Console.readLine();
        StringValidator.requireNonBlank(input);

        return input;
    }

    /**
     * 진행할 라운드 수를 입력받는다.
     *
     * @return 사용자가 입력한 라운드 수
     */
    public int readRounds() {
        System.out.println(ROUND_INPUT);

        String input = Console.readLine();

        StringValidator.requireNonBlank(input);
        NumberValidator.requireNumber(input);

        int rounds = Integer.parseInt(input);
        NumberValidator.requireGreaterThan(rounds, MIN_ROUND_VALUE, NOT_POSITIVE_NUMBER.getMessage());

        return rounds;
    }
}
