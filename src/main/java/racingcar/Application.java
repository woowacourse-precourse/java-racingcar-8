package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Application {

    private static final int FORWARD_THRESHOLD = 4;
    private static final int MAX_NAME_LENGTH = 5;
    private static final String CAR_NAME_DELIMITER = ",";
    private static final String CAR_MOVEMENT_CHAR = "-";

    public static void main(String[] args) {
        final List<String> carNames = readCarNames();
        final int roundCount = readRoundCount();
        final Map<String, Integer> carPositions = initializeCarPositions(carNames);

        System.out.println();
        System.out.println("실행 결과");
        runRace(carPositions, roundCount);

        printWinners(findWinners(carPositions));
    }

    private static List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        final String input = Console.readLine();
        final List<String> carNames = parseCarNames(input);
        validateCarNames(carNames);
        return carNames;
    }

    private static List<String> parseCarNames(final String input) {
        final List<String> carNames = new ArrayList<>();
        final String[] names = input.split(CAR_NAME_DELIMITER);
        for (String name : names) {
            carNames.add(name.trim());
        }
        return carNames;
    }

    private static void validateCarNames(final List<String> carNames) {
        for (String name : carNames) {
            if (name.length() > MAX_NAME_LENGTH) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }
        }
    }

    private static int readRoundCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Integer.parseInt(Console.readLine());
    }

    private static Map<String, Integer> initializeCarPositions(final List<String> carNames) {
        final Map<String, Integer> positions = new HashMap<>();
        for (String name : carNames) {
            positions.put(name, 0);
        }
        return positions;
    }

    private static void runRace(final Map<String, Integer> carPositions, final int roundCount) {
        for (int round = 0; round < roundCount; round++) {
            executeRound(carPositions);
            printRoundResult(carPositions);
            System.out.println();
        }
    }

    private static void executeRound(final Map<String, Integer> carPositions) {
        for (String carName : carPositions.keySet()) {
            if (shouldMoveForward()) {
                carPositions.put(carName, carPositions.get(carName) + 1);
            }
        }
    }

    private static boolean shouldMoveForward() {
        final int randomValue = Randoms.pickNumberInRange(0, 9);
        return randomValue >= FORWARD_THRESHOLD;
    }

    private static void printRoundResult(final Map<String, Integer> carPositions) {
        for (Map.Entry<String, Integer> entry : carPositions.entrySet()) {
            System.out.println(entry.getKey() + " : " + createPositionDisplay(entry.getValue()));
        }
    }

    private static String createPositionDisplay(final int position) {
        return CAR_MOVEMENT_CHAR.repeat(Math.max(0, position));
    }

    private static List<String> findWinners(final Map<String, Integer> carPositions) {
        final int maxPosition = findMaxPosition(carPositions);
        final List<String> winners = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : carPositions.entrySet()) {
            if (entry.getValue() == maxPosition) {
                winners.add(entry.getKey());
            }
        }
        return winners;
    }

    private static int findMaxPosition(final Map<String, Integer> carPositions) {
        int maxPosition = 0;
        for (int position : carPositions.values()) {
            if (position > maxPosition) {
                maxPosition = position;
            }
        }
        return maxPosition;
    }

    private static void printWinners(final List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
