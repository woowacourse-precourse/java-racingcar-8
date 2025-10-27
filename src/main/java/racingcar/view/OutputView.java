package racingcar.view;

import java.util.List;
import racingcar.model.Car;

public class OutputView {

    public void printCarNameInputPrompt() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public void printRoundCountInputPrompt() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public void printRaceRoundResultHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRaceRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + ("-").repeat(car.getDistance()));
        }
        System.out.println();
    }

    public void printWinners(List<String> winnerNames) {
        String winners = String.join(", ", winnerNames);
        System.out.println("최종 우승자 : " + winners);
    }
}
