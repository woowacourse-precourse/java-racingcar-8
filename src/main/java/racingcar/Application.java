package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        String carNamesInput = getCarNamesInput();
        validateCarNames(carNamesInput);

        String attemptCountInput = getAttemptCountInput();
        validateAttemptCount(attemptCountInput);
    }

    private static String getCarNamesInput() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    private static String getAttemptCountInput() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }

    // --- 검증 로직 ---

    private static void validateCarNames(String carNamesInput) {
        // 이름이 아예 비어있는 경우 ("")
        if (carNamesInput.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }

        String[] names = carNamesInput.split(",");
        for (String name : names) {
            validateNameLength(name);
        }
    }

    private static void validateNameLength(String name) {
        // 쉼표(,) 사이가 비어있는 경우 (e.g., ",,pobi")
        if (name.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    private static void validateAttemptCount(String attemptCountInput) {
        // 시도 횟수가 비어있는 경우
        if (attemptCountInput.isEmpty()) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }

        for (char c : attemptCountInput.toCharArray()) {
            validateIsDigit(c);
        }

        // 시도 횟수가 0인 경우
        int count = Integer.parseInt(attemptCountInput);
        if (count < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }
    }

    private static void validateIsDigit(char c) {
        if (!Character.isDigit(c)) {
            throw new IllegalArgumentException("시도 횟수는 숫자만 가능합니다.");
        }
    }
}