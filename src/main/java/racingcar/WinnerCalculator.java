package racingcar;

import java.util.ArrayList;
import java.util.List;

public class WinnerCalculator {
    /**
     * 최대 이동 거리를 계산한다.
     *
     * @param cars 자동차 목록
     * @return 최대 이동 거리
     */
    public int calculateMaxPosition(List<Car> cars) {
        int maxPosition = 0;
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }

    /**
     * 우승자 목록을 추출한다.
     *
     * @param cars 자동차 목록
     * @return 우승자 목록
     */
    public List<String> findWinners(List<Car> cars) {
        int maxPosition = calculateMaxPosition(cars);
        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }
        return winners;
    }
}
