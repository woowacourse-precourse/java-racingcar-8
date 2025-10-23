package racingcar.domain.racing;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import racingcar.domain.car.Car;
import racingcar.domain.car.Cars;

public class Racing {

    private final Cars cars;
    private final RacingRound racingRound;

    public Racing(final Cars cars, final Integer racingRound) {
        this.cars = cars;
        this.racingRound = new RacingRound(racingRound);
    }

    public void play() {
        for (int i = 0; i < racingRound.getValue(); i++) {
            updateCarPositions();
            cars.print();
            System.out.println();
        }
    }

    public List<Car> getWinners() {
        final int maxDistance = getMaxDistance();

        return cars.getValue().stream()
                .filter(car -> car.getDistance() == maxDistance)
                .toList();
    }

    private int getMaxDistance() {
        return cars.getValue().stream()
                .mapToInt(Car::getDistance)
                .max()
                .orElseThrow(() -> new IllegalArgumentException("자동차 거리 최대 값을 찾을 수 없습니다."));
    }

    private void updateCarPositions() {
        for (final Car car : cars.getValue()) {
            car.randomMove(Randoms.pickNumberInRange(0, 9));
        }
    }

    public Cars getCars() {
        return cars;
    }

    public Integer getRacingRound() {
        return racingRound.getValue();
    }
}
