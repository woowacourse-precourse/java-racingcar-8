package racingcar;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.Arrays;
import java.util.List;

public class Application {
    static final int MAX_ATTEMPT_COUNT = 100;
    static final int MAX_CAR_COUNT = 10;
    static final int MAX_CAR_NAME = 5;

    public static void main(String[] args) {
        String carNames = readCarNames();
        parseAndValidateCarName(carNames);
        String attemptCountInput = readAttemptCount();
        int attemptCount = parseAndValidateAttemptCount(attemptCountInput);
    }

    private static String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return readLine();
    }

    private static String readAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return readLine();
    }

    private static void parseAndValidateCarName(String carName) {
        //4. 빈 문자 금지
        if (carName == null || carName.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 경주할 자동차 이름을 입력해주세요.");
        }

        //3. 공백제거
        List<String> carNameList = Arrays.stream(carName.split(","))
                .map(String::trim)
                .toList();

        //4. 빈 문자 금지
        if (carNameList.stream().anyMatch(String::isBlank)) {
            throw new IllegalArgumentException("[ERROR] 경주할 자동차 이름을 입력해주세요.");
        }

        //1. 중복이름 비허용
        if (carNameList.size() > carNameList.stream().distinct().count()) {
            throw new IllegalArgumentException("[ERROR] 중복 이름은 허용되지 않습니다.");
        }

        //5. 자동차 수 제한 10대
        if (carNameList.size() > MAX_CAR_COUNT) {
            throw new IllegalArgumentException("[ERROR] 자동차 수는 " + MAX_CAR_COUNT + "대까지 가능합니다.");
        }

        //2. 길이 1~5글자
        if (carNameList.stream().anyMatch(s -> s.length() > MAX_CAR_NAME)) {
            throw new IllegalArgumentException("[ERROR] 자동차 이름은 " + MAX_CAR_NAME + "글자를 넘을 수 없습니다.");
        }
    }

    private static int parseAndValidateAttemptCount(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 비어 있을 수 없습니다.");
        }
        int attemptCount = toInt(input);
        if (attemptCount <= 0 || attemptCount > MAX_ATTEMPT_COUNT) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수가 올바르지 않습니다.");
        }
        return attemptCount;
    }

    private static int toInt(String input) {
        return Integer.parseInt(input);
    }

}
