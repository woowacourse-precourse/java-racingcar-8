package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Car;

import java.util.List;

public class RacingGame {
    private final static int MOVE_CONTION_VALUE = 4;
    private final static String POSITION_MARKER = "-";
    private final List<Car> carList;

    public RacingGame(List<String> carNames) {
        carList = carNames.stream()
                          .map(Car::new)
                          .toList();
    }

    public void playOneRound() {
        for (Car car : carList) {
            if (canMove()) {
                car.move();
            }
        }
    }

    public String getRoundResult() {
        StringBuilder rountResult = new StringBuilder();
        for (Car car : carList) {
            rountResult.append(car.getName());
            rountResult.append(" : ");
            rountResult.append(POSITION_MARKER.repeat(car.getPosition()));
            rountResult.append("\n");
        }
        return rountResult.toString();
    }

    public List<String> getWinnerResult() {
        int maxPosition = getMaxPosition();
        return carList.stream()
                      .filter(car -> car.getPosition() == maxPosition)
                      .map(Car::getName)
                      .toList();
    }

    private int getMaxPosition() {
        return carList.stream()
                      .mapToInt(Car::getPosition)
                      .max()
                      .orElse(0);
    }

    private boolean canMove() {
        if (Randoms.pickNumberInRange(0, 9) >= MOVE_CONTION_VALUE) {
            return true;
        }
        return false;
    }
}
