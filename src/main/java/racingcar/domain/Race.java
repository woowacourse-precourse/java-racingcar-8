package racingcar.domain;

import racingcar.view.OutputView;

import java.util.List;

public class Race {

    private final List<Car> cars;
    private final int tryCount;

    public Race(List<Car> cars, int tryCount) {
        this.cars = cars;
        this.tryCount = tryCount;
    }

    public void start() {
        // 경주 실행 안내문 출력
        OutputView.printResultHeader();

        // 매 Race마다 임의로 움직이고, 결과 출력
        for (int i = 0; i < tryCount; i++) {
            for (Car car : cars) {
                car.randomRace();
            }
            OutputView.printCars(cars);
        }
    }

    // 최종 우승자 확인
    public List<String> getWinners() {
        return WinnerCalculator.calculate(cars);
    }
}
