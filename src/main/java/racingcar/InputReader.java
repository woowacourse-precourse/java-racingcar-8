package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class InputReader {

    // 자동차 이름 입력
    public String inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        validateCarNames(input);
        return input;
    }

    // 시도 횟수 입력
    public int inputIntervalCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        return parseAndValidateCount(input);
    }


    // 전체 자동차 이름 입력 유효성 검사 (Null값, 빈 문자열)
    private void validateCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }
        List<String> names = Arrays.asList(input.split(","));
        for (String name : names) {
            validateNameLength(name.trim());
        }
    }

    // 개별 자동차 이름 유효성 검사 (1~5자)
    private void validateNameLength(String name) {
        if (name.isEmpty() || name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하여야 합니다. (잘못된 이름: " + name + ")");
        }
    }

    // 2. 시도 횟수 파싱 및 유효성 검사 (숫자, 양수)
    private int parseAndValidateCount(String input) {
        try {
            int count = Integer.parseInt(input.trim());
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 유효한 숫자 형식이어야 합니다.");
        }
    }
}