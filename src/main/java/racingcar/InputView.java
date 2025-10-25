package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

    private static final int MAX_NAME_LENGTH = 5;

    // 경주할 자동차 이름들을 쉼표(,)를 기준으로 구분하여 입력받는 기능
    public static List<String> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        List<String> carNames = parseNames(input);
        validateCarNames(carNames);
        return carNames;
    }

    // 시도 횟수 입력 기능
    public static int getTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return parseAndValidateTryCount(input);
    }

    // 입력된 문자열을 정수로 변환하고 유효성을 검증합니다.
    private static int parseAndValidateTryCount(String input) {
        try {
            int count = Integer.parseInt(input.trim());
            // 시도 횟수가 1 이상의 정수 형태인지 확인하고, 유효하지 않은 경우 IllegalArgumentException을 발생시킨다.
            if (count < 1) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 정수만 가능합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            // 정수 외의 값이 들어왔을 경우
            throw new IllegalArgumentException("시도 횟수는 숫자만 입력 가능합니다.");
        }
    }

    // 입력 문자열을 이름 목록으로 분리합니다.
    private static List<String> parseNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        return Arrays.stream(input.split(","))
                .map(String::trim) // 이름 앞뒤 공백 제거
                .collect(Collectors.toList());
    }

    // 자동차 이름이 5자 이하인지 확인하고, 초과할 경우 IllegalArgumentException을 발생시킨다.
    private static void validateCarNames(List<String> carNames) {
        for (String name : carNames) {
            if (name.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException("자동차 이름은 " + MAX_NAME_LENGTH + "자 이하만 가능합니다. (잘못된 이름: " + name + ")");
            }
            if (name.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
            }
        }
    }
}
