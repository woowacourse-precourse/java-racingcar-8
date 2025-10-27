package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;
import java.util.stream.Collectors;

public class Application {
    public static Map<String, Integer> userMap = new HashMap<String, Integer>();

    public static void main(String[] args) {
        System.out.println("경주할 자동차를 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String firstInput = Console.readLine();
        validateFirstInput(firstInput);

        String[] splitCarNames = firstInput.split(",");

        for (String carName : splitCarNames) {
            validateCarName(carName);
            userMap.put(carName, 0);
        }
        System.out.println("시도할 횟수는 몇 회인가요?");
        String secondInput = Console.readLine();

        List<String> winners = null;

        System.out.println("실행 결과");
        validateSecondInput(secondInput);

        for (int i = 0; i < Integer.valueOf(secondInput); i++) {
            for (String carName : splitCarNames) {
                System.out.print(carName + " : ");
                int randomValue = printRandomValue(0, 9);
                printResult(carName, randomValue);
                System.out.println();
            }

            Integer maxValue = userMap.values()
                    .stream()
                    .max(Integer::compare)
                    .orElse(Integer.MAX_VALUE);
            winners = userMap.entrySet()
                    .stream()
                    .filter(entry -> entry.getValue() == maxValue)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toList());
        }
        toFindWinners(winners);
    }

    private static void validateFirstInput(String firstInput) {
        if (firstInput.isBlank()) {
            throw new IllegalArgumentException("잘못된 자동차 이름입니다. 다시 입력해주세요.");
        }
    }

    private static void validateCarName(String carName) {
        if (carName.matches("[+-]?\\d*(\\.\\d+)?")) {
            throw new IllegalArgumentException("잘못된 자동차 이름입니다.(문자가 아닌 값 사용) 다시 입력해주세요.");
        }
        if (carName.length() > 5) {
            throw new IllegalArgumentException("잘못된 자동차 이름입니다.(글자수 제한 5) 다시 입력해주세요.");
        }
    }

    private static void validateSecondInput(String secondInput) {
        if (secondInput.isBlank()) {
            throw new IllegalArgumentException("잘못된 횟수를 입력했습니다.(빈 문자 사용) 다시 입력해주세요.");
        }

        if (!secondInput.matches("[+-]?\\d*(\\.\\d+)?")) {
            throw new IllegalArgumentException("잘못된 횟수를 입력했습니다.(문자 사용) 다시 입력해주세요.");
        }

        if (Integer.valueOf(secondInput) < 0) {
            throw new IllegalArgumentException("잘못된 횟수를 입력했습니다.(음수 사용) 다시 입력해주세요.");
        }
    }

    private static int printRandomValue(int startNumber, int endNumber) {
        return Randoms.pickNumberInRange(startNumber, endNumber);
    }

    private static void printResult(String carName, int randomValue) {
        if (randomValue >= 4) {
            // successDrow가 이루어지면 반드시 밖으로 빠져 나와야 함
            successDrow(carName);
            return;
        }
        failDrow(carName);
    }

    private static void successDrow(String carName) {
        if (userMap.containsKey(carName)) {
            Integer userValue = userMap.get(carName);
            userValue++;
            for (int i = 0; i < userValue; i++) {
                System.out.print("-");
            }
            userMap.put(carName, userValue);
        }
    }

    private static void failDrow(String carName) {
        for (int i = 0; i < userMap.get(carName); i++) {
            System.out.print("-");
        }
    }

    private static void toFindWinners(List<String> winners) {
        System.out.print("최종 우승자 : ");
        int winnersSize = winners.size();
        for (String winnerName : winners) {

            if (winnersSize >= 2) {
                System.out.print(winnerName);
                System.out.print(", ");
                winnersSize--;
                continue;
            }
            System.out.print(winnerName);
        }
    }
}
