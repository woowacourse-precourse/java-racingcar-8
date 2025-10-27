package racingcar.service;

import racingcar.domain.Cars;
import racingcar.io.OutputHandler;

import java.util.List;

/**
 * 자동차 경주 게임의 핵심 비즈니스 로직을 담당하는 서비스 클래스
 * 게임의 전체 흐름을 관리한다.
 */
public class RacingService {
    private final Cars cars;
    private final int attemptCount;

    /**
     * 자동차 경주 게임을 초기화한다.
     *
     * @param carNames 자동차 이름 목록
     * @param attemptCount 시도 횟수
     */
    public RacingService(List<String> carNames, int attemptCount) {
        this.cars = new Cars(carNames);
        this.attemptCount = attemptCount;
    }

    /**
     * 자동차 경주 게임을 실행한다.
     * 지정된 횟수만큼 모든 자동차가 전진을 시도하고 결과를 출력한다.
     */
    public void runGame() {
        System.out.println(OutputHandler.message("EXECUTION_RESULT"));
        
        for (int round = 0; round < attemptCount; round++) {
            cars.tryMoveAll();
            List<String> carPositions = cars.getCarPositionStrings();
            System.out.print(OutputHandler.roundResult(carPositions));
        }
    }

    /**
     * 최종 우승자를 결정하고 결과를 출력한다.
     */
    public void announceWinners() {
        List<String> winners = cars.getWinners();
        System.out.println(OutputHandler.winners(winners));
    }
}
