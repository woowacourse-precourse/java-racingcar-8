package racingcar.view;

import racingcar.model.Car;

import java.util.List;

public class OutputView {
    public void executionResults(List<Car> cars) {
        System.out.println("실행 결과");
        cars.forEach(car -> System.out.println(car.toString()));
    }
    public void showWinner(String names) {
        System.out.println("최종 우승자 : " + names);
    }
}
