package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.validator.CarNameValidator;
import racingcar.validator.AttemptCountValidator;

import java.util.ArrayList;
import java.util.List;

public class InputView {

    public List<String> inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String rawCarNames = Console.readLine();
        return parseCarNames(rawCarNames);
    }

    public int inputAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String rawAttemptCount = Console.readLine();
        return parseAttemptCount(rawAttemptCount);
    }

    public static List<String> parseCarNames(String rawCarNames) {
        String[] tokens = rawCarNames.split(",");
        List<String> parsedCarList = new ArrayList<>();

        for (String token : tokens) {
            String name = token.trim();

            // 자동차 이름 검증 (빈 문자열, 공백, 5자 초과 여부)
            CarNameValidator.validate(name);
            parsedCarList.add(name);
        }
        return parsedCarList;
    }

    public static int parseAttemptCount(String rawAttemptCount) {
        // 정수, 1 이상 여부 검증
        AttemptCountValidator.validate(rawAttemptCount);
        return Integer.parseInt(rawAttemptCount.trim());
    }
}