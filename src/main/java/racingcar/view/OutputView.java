package racingcar.view;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.model.Car;

public class OutputView {
    public void outputCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public void outputNumber() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public void outputExecutionResult() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRounds(List<List<Car>> raceResults) {
        for (int i = 0; i < raceResults.size(); i++) {
            for (Car car : raceResults.get(i)) {
                System.out.println(car.getCarName() + " : " + "-".repeat(car.getPosition()));
            }
            System.out.println();
        }
    }

    public void printWinners(List<Car> winners) {
        String winnerNames = winners.stream()
                .map(Car::getCarName)
                .collect(Collectors.joining(", "));
        System.out.println("최종 우승자 : " + winnerNames);
    }
}
