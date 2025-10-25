package racingcar.model;

import java.util.List;

/**
 * 자동차 경주 게임의 진행을 관리합니다.
 * Car 목록과 이동 전략을 가집니다.
 */
public class RacingGame {

    private final List<Car> cars;
    private final MoveStrategy moveStrategy;

    public RacingGame(List<Car> cars, MoveStrategy moveStrategy) {
        this.cars = cars;
        this.moveStrategy = moveStrategy;
    }

    /**
     * 1회의 라운드를 진행합니다. 모든 차가 이동 전략에 따라 움직입니다.
     */
    public void runRound() {
        for (Car car : cars) {
            car.move(moveStrategy);
        }
    }

    /**
     * 현재 자동차 목록의 불변 복사본을 반환합니다.
     */
    public List<Car> getCars() {
        return List.copyOf(cars);
    }
}