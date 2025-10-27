package racingcar.view;

import racingcar.model.Car;
import racingcar.model.Cars;

import java.util.List;

public class OutputView {
    private OutputView() {
        // 인스턴스화 방지
    }

    //회차별 자동차 상태 출력
    public static void printRaceStatus(Cars cars) {
        List<Car> carList = cars.getCars();
        for (Car car : carList) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println(); // 회차 사이 빈 줄
    }


    public static void printStart() {
        System.out.println("== 자동차 경주 시작 ==");
    }

}
