package racingcar.view;

import racingcar.model.Car;
import racingcar.model.Cars;

public class ConsoleOutput {

    public void printStartMessage() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public void printCountMessage() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public void printResultMessage() {
        System.out.println("실행 결과");
    }

    public void printResult(Cars cars) {
        for (Car car : cars.toList()) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
    }

    public void printWinner(Cars cars) {
        System.out.println("최종 우승자 : " + String.join(", ", cars.findWinner()));
    }
}
