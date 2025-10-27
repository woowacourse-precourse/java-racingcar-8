package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름 쉼표(,) 기준으로 구분)");
        String carNameString = Console.readLine();
        System.out.println("시도할 횟수는 몇 회인가요?");
        String tryCountString = Console.readLine();

        List<String> carList = new ArrayList<>(List.of(carNameString.split(",")));
        int tryCount = Integer.parseInt(tryCountString);

        RacingGame racingGame = new RacingGame(carList, tryCount);
        racingGame.run();
    }
}

class RacingGame {
    private final List<String> carList;
    private final int tryCount;
    private final Map<String, Integer> carPointsMap;

    public RacingGame(List<String> carList, int tryCount) {
        this.carList = carList;
        this.tryCount = tryCount;
        this.carPointsMap = carList.stream()
                .collect(Collectors.toMap(carName -> carName, carName -> 0));
    }

    public void run() {
        System.out.println("\n실행 결과");
        for (int i = 0; i < tryCount; i++) {
            runRound();
            printRoundResult();
        }
        List<String> winnerList = findWinner();
        printWinner(winnerList);
    }

    private void runRound() {
        for (String carName : carList) {
            int randomValue = Randoms.pickNumberInRange(0, 9);
            if (randomValue >= 4) {
                carPointsMap.merge(carName, 1, Integer::sum);
            }
        }
    }

    private void printRoundResult() {
        carPointsMap.forEach((carName, carPoints) -> {
            String dashes = "-".repeat(carPoints);
            System.out.println(carName + " : " + dashes);
        });
        System.out.println();
    }

    private List<String> findWinner() {
        int maxScore = carPointsMap.values().stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(0);

        return carPointsMap.entrySet().stream()
                .filter(entry -> entry.getValue() == maxScore)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private void printWinner(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}