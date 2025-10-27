package racingcar.domain;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class RacingCar {
    private final List<Car> cars;

    public RacingCar(List<Car> cars) {
        if (cars == null || cars.isEmpty()) {
            throw new IllegalArgumentException("자동차 목록은 비어 있을 수 없습니다.");
        }
        this.cars = new ArrayList<>(cars);
    }

    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }

    // 한 라운드 실행: 각 자동차가 난수 기반으로 이동 시도
    public void raceOnce(RandomNumberGenerator rng) {
        for (Car car : cars) {
            car.move(rng.nextInt(0, 9));
        }
    }

    // 최종 우승자(들) 반환
    public List<String> winners() {
        int max = cars.stream()
                .map(Car::getPosition)
                .max(Comparator.naturalOrder())
                .orElse(0);

        return cars.stream()
                .filter(c -> c.getPosition() == max)
                .map(Car::getName)
                .collect(Collectors.toList());
    }

    // 랜덤 생성 전략 (테스트/대체 용이)
    @FunctionalInterface
    public interface RandomNumberGenerator {
        int nextInt(int startInclusive, int endInclusive);
    }
}
