package racingcar.domain;

import racingcar.strategy.MoveStrategy;
import racingcar.view.OutputView;
import java.util.ArrayList;
import java.util.List;

// 자동차 경주 게임의 진행 로직을 담당하는 도메인 객체
public class RacingGame {
    private final List<Car> cars;
    private final int racingCount;
    private final MoveStrategy moveStrategy;

    // 자동차 이름들, 시도 횟수, 이동 전략을 받아 게임 생성
    public RacingGame(List<String> carNames, int racingCount, MoveStrategy moveStrategy) {
        this.cars = CarFactory.createCars(carNames);
        this.racingCount = racingCount;
        this.moveStrategy = moveStrategy;
    }

    // 게임을 시작하고 결과를 출력
    public void start() {
        OutputView.printExecutionResult();
        for (int i = 0; i < racingCount; i++) {
            playOneRound();
            OutputView.printRoundResult(cars);
        }
        announceWinners();
    }

    // 한 라운드를 진행 (모든 자동차를 한 번씩 이동)
    private void playOneRound() {
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            car.move(moveStrategy);
        }
    }

    // 우승자를 찾아 출력
    private void announceWinners() {
        List<String> winners = findWinners();
        OutputView.printWinners(winners);
    }

    // 최대 위치에 있는 자동차들을 우승자로 선정
    private List<String> findWinners() {
        int maxPosition = findMaxPosition();
        List<String> winners = new ArrayList<>();

        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }

        return winners;
    }

    // 자동차들 중 최대 이동 거리를 찾음
    private int findMaxPosition() {
        int max = 0;
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            if (car.getPosition() > max) {
                max = car.getPosition();
            }
        }
        return max;
    }

    // 참가 중인 자동차 리스트 반환
    public List<Car> getCars() {
        return cars;
    }
}

