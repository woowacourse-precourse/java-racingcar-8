package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        String carNamesInput = getCarNamesInput();
        Map<String, Integer> carMap = getCarNamesMap(carNamesInput);
        int attempts = getAttempts();

        runRace(carMap, attempts);
        showWinners(carMap);
    }

    private static String getCarNamesInput() {
        System.out.println("경주할 자동차 이름을 입력하세요. (이름은 쉼표(,) 기준으로 구분)");
        String carNamesInputRaw = Console.readLine().trim();
        validateCarNamesInputNotEmpty(carNamesInputRaw);
        return carNamesInputRaw;
    }

    private static void validateCarNamesInputNotEmpty(String carNamesInputRaw) {
        if (carNamesInputRaw.isEmpty()) {
            throw new IllegalArgumentException("carNamesInput.empty");
        }
    }

    private static Map<String, Integer> getCarNamesMap(String carNamesInput) {
        String[] rawCarNames = carNamesInput.split(",");
        Map<String, Integer> carMap = new HashMap<>();

        for (String rawCarName : rawCarNames) {
            String carName = rawCarName.trim();
            validateCarName(carName, carMap);
            carMap.put(carName, 0);
        }
        return carMap;
    }

    private static void validateCarName(String carName, Map<String, Integer> carMap) {
        if (carName.isEmpty()) {
            throw new IllegalArgumentException("carNamesInput.empty");
        }
        if (carName.length() > 5) {
            throw new IllegalArgumentException("carNamesInput.too_long");
        }
        if (carMap.get(carName)!= null) {
            throw new IllegalArgumentException("carNamesInput.duplicate");
        }
    }

    private static int getAttempts() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String attemptsInput = Console.readLine().trim();
        validateAttemptsInput(attemptsInput);

        int attempts = parseAttempts(attemptsInput);
        validateAttemptsValue(attempts);

        return attempts;
    }

    private static int parseAttempts(String attemptsInput) {
        try{
            return Integer.parseInt(attemptsInput);
        } catch (Exception e) {
            throw new IllegalArgumentException("attemptsInput.parse.fail");
        }
    }

    private static void validateAttemptsInput(String attemptsInput) {
        if (attemptsInput.isEmpty()) {
            throw new IllegalArgumentException("attemptsInput.empty");
        } else if (!attemptsInput.matches("^[0-9]+$")) {
            throw new IllegalArgumentException("attemptsInput.number");
        }
    }

    private static void validateAttemptsValue(int attempts) {
        if (attempts < 1) {
            throw new IllegalArgumentException("attemptsInput.lt.1");
        }
    }

    private static void runRace(Map<String, Integer> carMap, int attempts) {
        System.out.println("\n실행 결과");
        for (int i = 0; i < attempts; i++) {
            executeRound(carMap);
            System.out.println();
        }
    }

    private static void executeRound(Map<String, Integer> carMap) {
        for (String carName : carMap.keySet()) {
            moveCar(carMap, carName);
            printCarStatus(carMap, carName);
        }
    }

    private static void printCarStatus(Map<String, Integer> carMap, String carName) {
        int travel = carMap.get(carName);
        String travelDashes = makeDashes(travel);
        System.out.printf("%s : %s\n",carName,travelDashes);
    }

    private static String makeDashes(int travel) {
        return "-".repeat(travel);
    }

    private static void moveCar(Map<String, Integer> carMap, String carName) {
        int r = Randoms.pickNumberInRange(0, 9);
        if (r >= 4) {
            carMap.put(carName, carMap.get(carName) + 1);
        }
    }

    private static void showWinners(Map<String, Integer> carMap) {
        int maxTravel = getMaxTravel(carMap);
        List<String> winners = findWinners(carMap, maxTravel);

        System.out.printf("최종 우승자 : %s" , String.join(", ", winners));
    }

    private static int getMaxTravel(Map<String, Integer> carMap) {
        return carMap.values()
                .stream()
                .max(Integer::compareTo)
                .orElse(0);// <- 비어있어도 0
    }

    private static List<String> findWinners(Map<String, Integer> carMap, int maxTravel) {
        return carMap.entrySet()
                .stream()
                .filter(e -> e.getValue().equals(maxTravel))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
