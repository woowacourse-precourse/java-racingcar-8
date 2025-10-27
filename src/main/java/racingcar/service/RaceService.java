package racingcar.service;

import racingcar.model.Car;
import racingcar.service.move.MoveStrategy;
import racingcar.view.OutputView;

import java.util.List;

/*
* 실제 경주를 진행하는 핵심 서비스 클래스
* - 주어진 이동 횟수 동안 모든 자동차를 순차적으로 이동시킴
* - 각 라운드마다 OutputView를 통해 경주 결과 출력
* */
public class RaceService {
    private final OutputView outputView;

    public RaceService() {
        this.outputView = new OutputView();
    }

    public void runRace(List<Car> cars, int moveCount, MoveStrategy moveStrategy) {
        System.out.println("실행 결과");

        for(int i=0; i<moveCount; i++) {
            for(Car car : cars) {
                if (moveStrategy.isMovable()) {
                    car.move();
                }
            }
            outputView.printRoundResult(cars);
        }
    }
}
