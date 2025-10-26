package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.LinkedHashMap;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Application app = new Application();
        app.racingcar();
    }

    public void racingcar() {
        String carNames = inputCarNames();
        List<String> carNamesList= parseCarNames(carNames);
        validateCarNameLength(carNamesList);
        int count = inputCount();
        Map<String, Integer> carNamesMap = initializeCarPositions(carNamesList);
        for (int i = 0; i < count; i++) {
            moveRacingCars(carNamesMap);
            printCarPositions(carNamesMap);
        }
        List<String> winnersList = findWinners(carNamesMap);
        printWinners(winnersList);
    }

    public void moveRacingCars(Map<String, Integer> carNamesMap) {
        for(String carName: carNamesMap.keySet()) {
            int randomNumber = generateRandomNumbers();
            if (isGreaterThanOrEqualFour(randomNumber)) {
                moveForward(carNamesMap, carName);
            }
        }
    }

    public String inputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    public int inputCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("숫자만 입력 가능");
        }
        return Integer.parseInt(input);
    }

    public List<String> parseCarNames(String carNames) {
        String[] parseCarNameArray = carNames.split(",");
        List<String> result = Arrays.stream(parseCarNameArray).toList();
        return result;
    }

    public void validateCarNameLength(List<String> carNamesArray) {
        for (String carName : carNamesArray) {
            if (carName.length() > 5) {
                throw new IllegalArgumentException("5자 이하인 이름만 가능합니다.");
            }
        }
    }

    public int generateRandomNumbers() {
        return Randoms.pickNumberInRange(0, 9);
    }

    public Map<String,Integer> initializeCarPositions(List<String> carNamesArray) {
        Map<String, Integer> carPositions = new LinkedHashMap<>();
        for (String carName : carNamesArray) {
            carPositions.put(carName, 0);
        }
        return carPositions;
    }

    public void moveForward(Map<String, Integer> carPositions, String carName) {
        carPositions.put(carName,carPositions.get(carName) + 1);
    }

    public boolean isGreaterThanOrEqualFour(int randomNumber) {
        if (randomNumber >= 4) {
            return true;
        } else {
            return false;
        }
    }

    public void printCarPositions(Map<String,Integer> carPositions) {
        for (String carName: carPositions.keySet()) {
            System.out.println(buildStringCarPosition(carName,carPositions.get(carName)));
        }
        System.out.println();
    }

    public String buildStringCarPosition(String carName, int position) {
        return carName + " : " + "-".repeat(position);

    }

    public List<String> findWinners(Map<String, Integer> carPositions) {
        int maxPosition = findMaxPosition(carPositions);
        List<String> winners = new ArrayList<>();
        for (String carName: carPositions.keySet()) {
            if (carPositions.get(carName) == maxPosition) {
                winners.add(carName);
            }
        }
        return winners;
    }

    public int findMaxPosition(Map<String, Integer> carPositions) {
        int winnerPositions = 0;
        for (String carName: carPositions.keySet()) {
            if (carPositions.get(carName) > winnerPositions) {
                winnerPositions = carPositions.get(carName);
            }
        }
        return winnerPositions;
    }

    public void printWinners(List<String> winners) {
        StringBuilder winnerString = new StringBuilder();
        winnerString.append("최종 우승자 : ");
        for (String winner: winners) {
            winnerString.append(winner);
            winnerString.append(", ");
        }
        String result = winnerString.toString();
        if(!winners.isEmpty()) {
            result = result.substring(0, result.length() - 2);
        }
        System.out.println(result);
    }

}
