package racingcar;

import static camp.nextstep.edu.missionutils.Console.readLine;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Application {
    static final int MAX_ATTEMPT_COUNT = 100;
    static final int MAX_CAR_COUNT = 10;
    static final int MAX_CAR_NAME = 5;
    static final int POSITION_INITIAL_VALUE = 0;
    static final int FORWARD_CONDITION_VALUE = 4;

    public static void main(String[] args) {
        String carNamesInput = readCarNames();
        List<String> carNames = parseAndValidateCarName(carNamesInput);
        String attemptCountInput = readAttemptCount();
        int attemptCount = parseAndValidateAttemptCount(attemptCountInput);
        Map<String, Integer> carPositions = initializeGame(carNames);
        startGame(attemptCount, carPositions, carNames);
        printWinners(carPositions, carNames);
    }

    private static String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return readLine();
    }

    private static String readAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return readLine();
    }

    private static List<String> parseAndValidateCarName(String carName) {
        List<String> carNameList = Arrays.stream(carName.split(","))
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .toList();

        if (carNameList.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 경주할 자동차 이름을 입력해주세요.");
        }

        if (carNameList.size() > carNameList.stream().distinct().count()) {
            throw new IllegalArgumentException("[ERROR] 중복 이름은 허용되지 않습니다.");
        }

        if (carNameList.size() > MAX_CAR_COUNT) {
            throw new IllegalArgumentException("[ERROR] 자동차 수는 " + MAX_CAR_COUNT + "대까지 가능합니다.");
        }

        if (carNameList.stream().anyMatch(s -> s.length() > MAX_CAR_NAME)) {
            throw new IllegalArgumentException("[ERROR] 자동차 이름은 " + MAX_CAR_NAME + "글자를 넘을 수 없습니다.");
        }

        return carNameList;
    }

    private static int parseAndValidateAttemptCount(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 비어 있을 수 없습니다.");
        }
        if (!input.matches("[0-9]+")) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 숫자만 입력 가능합니다.");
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

    private static Map<String, Integer> initializeGame(List<String> carNames) {
        Map<String, Integer> carPositions = new LinkedHashMap<>();
        for (String carName : carNames) {
            carPositions.put(carName, POSITION_INITIAL_VALUE);
        }
        System.out.println("실행 결과");
        return carPositions;
    }

    private static void startGame(int attemptCount, Map<String, Integer> carPositions, List<String> carNames) {
        for (int i = 0; i < attemptCount; i++) {
            for (String carName : carNames) {
                int position = carPositions.get(carName);
                int num = Randoms.pickNumberInRange(0, 9);
                if (num >= FORWARD_CONDITION_VALUE) {
                    carPositions.put(carName, position + 1);
                }
                // 해쉬맵에 따른 실행결과 출력
                System.out.println(carName + " : " + "-".repeat(carPositions.get(carName)));
            }
        }
    }

    private static void printWinners(Map<String, Integer> carPositions, List<String> carNames) {
        int maxScore = Collections.max(carPositions.values());
        List<String> winners = new ArrayList<>();
        for (String carName : carNames) {
            if (carPositions.get(carName) == maxScore) {
                winners.add(carName);
            }
        }
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

}
