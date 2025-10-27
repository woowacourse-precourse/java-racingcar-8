package racingcar;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    static final int MAX_ATTEMPT_COUNT = 100;

    public static void main(String[] args) {
        String carNames = readCarNames();
        String attemptCount = readAttemptCount();
        parseAndValidateAttemptCount(attemptCount);
    }

    private static String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return readLine();
    }

    private static String readAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return readLine();
    }

    private static void parseAndValidateAttemptCount(String attemptCount) {
        if (attemptCount == null || attemptCount.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 비어 있을 수 없습니다.");
        }
        int count = toInt(attemptCount);
        if (count <= 0 || count > MAX_ATTEMPT_COUNT) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수가 올바르지 않습니다.");
        }
    }

    private static int toInt(String input) {
        return Integer.parseInt(input);
    }

}
