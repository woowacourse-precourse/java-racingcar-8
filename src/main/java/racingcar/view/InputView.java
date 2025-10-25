package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.Validator;

import java.util.List;

/**
 * 사용자의 입력을 받고, Validator를 통해 검증합니다.
 */
public class InputView {

    private static final String PROMPT_CAR_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String PROMPT_TRY_COUNT = "시도할 횟수는 몇 회인가요?";

    /**
     * 경주할 자동차 이름들을 입력받고 Validator로 검증하여 리스트로 반환합니다.
     * @return 유효성이 검증된 자동차 이름 리스트
     */
    public List<String> readCarNames() {
        System.out.println(PROMPT_CAR_NAMES);
        String input = Console.readLine();
        // Validator가 쉼표 분리, 중복 검사를 처리합니다.
        return Validator.validateCarNames(input);
    }

    /**
     * 시도할 횟수를 입력받고 Validator로 검증하여 정수로 반환합니다.
     * @return 유효성이 검증된 시도 횟수 (양의 정수)
     */
    public int readTryCount() {
        System.out.println(PROMPT_TRY_COUNT);
        String input = Console.readLine();
        // Validator가 숫자 변환 및 양수 검사를 처리합니다.
        return Validator.validateTryCount(input);
    }
}