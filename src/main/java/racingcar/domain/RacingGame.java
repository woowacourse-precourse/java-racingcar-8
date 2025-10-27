package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {

    private final List<RacingCar> racingCars = new ArrayList<>();

    public RacingGame(String carNames) {
        String[] tokens = carNames.split(",");

        if (tokens.length == 0) {
            throw new IllegalArgumentException("자동차 이름을 최소 1개 이상 입력해야 합니다.");
        }

        for (String token : tokens) {
            racingCars.add(new RacingCar(token));
        }
    }

    public List<RacingCar> start() {
        for (RacingCar racingCar : racingCars) {
            racingCar.race();
        }
        return new ArrayList<>(racingCars);
    }

    public List<String> getWinners() {
        int maxForwardCount = findMaxForwardCount();
        return findCarsByForwardCount(maxForwardCount);
    }

    private int findMaxForwardCount() {
        return racingCars.stream()
                .mapToInt(RacingCar::getForwardCount)
                .max()
                .orElse(0);
    }

    private List<String> findCarsByForwardCount(int forwardCount) {
        return racingCars.stream()
                .filter(car -> car.getForwardCount() == forwardCount)
                .map(RacingCar::getCarName)
                .toList();
    }
}