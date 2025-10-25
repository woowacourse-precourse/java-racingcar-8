package racingcar;

import racingcar.car.Car;
import racingcar.io.CarStatus;
import racingcar.io.Writer;

import java.util.*;

public class Race {
    private static final int MIN_CARS_REQUIRED = 2;

    private final List<Car> cars;
    private final int tryCount;
    private final Writer writer;

    private Race(List<Car> cars, int tryCount, Writer writer) {
        this.cars = cars;
        this.tryCount = tryCount;
        this.writer = writer;
    }

    public static Builder builder() {
        return new Builder();
    }

    public void start() {
        writer.printRaceResultHeader();
        for (int i = 0; i < tryCount; i++) {
            runCarsOneRound();
            printCurrentProgress();
        }
        closeRace();
    }

    private void runCarsOneRound() {
        cars.forEach(Car::run);
    }

    private void printCurrentProgress() {
        writer.printRaceProgress(
                cars.stream()
                        .map(car -> new CarStatus(car.getName(), car.getPosition()))
                        .toList()
        );
    }

    private void closeRace() {
        List<Car> winners = findWinners();
        printWinners(winners);
    }

    private List<Car> findWinners() {
        int maxPosition = findMaxPosition();
        return cars.stream().filter(car -> car.getPosition() == maxPosition).toList();
    }

    private int findMaxPosition() {
        return cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElseThrow(() -> new IllegalStateException("자동차가 한대도 등록되지 않았습니다."));
    }

    private void printWinners(List<Car> winners) {
        List<String> winnerNames = winners.stream()
                .map(Car::getName)
                .toList();
        writer.printRaceResult(winnerNames);
    }

    public static class Builder {
        private final List<Car> cars = new ArrayList<>();
        private Integer tryCount;
        private Writer writer;

        public Builder() {}

        public Builder setTryCount(int tryCount) {
            if(tryCount < 0) throw new IllegalArgumentException("시도 할 횟수는 0 이상이여야 합니다.");
            this.tryCount = tryCount;
            return this;
        }

        public Builder addCars(Collection<? extends Car> cars) {
            cars.forEach(this::addCar);
            return this;
        }

        private void addCar(Car carToAdd) {
            boolean isDuplicate = cars.stream().anyMatch(car -> car.equals(carToAdd));
            if(isDuplicate) throw new IllegalArgumentException("이미 동일 명의 자동차가 등록되었습니다.");
            cars.add(carToAdd);
        }

        public Builder setWriter(Writer writer) {
            this.writer = writer;
            return this;
        }

        public Race build() {
            validateRaceCondition();
            return new Race(cars, tryCount, writer);
        }

        private void validateRaceCondition() {
            if(tryCount == null) throw new IllegalStateException("시도 할 횟수를 지정하지 않았습니다.");
            if(writer == null) throw new IllegalStateException("writer가 등록되지 않았습니다.");
            if(cars.size() < MIN_CARS_REQUIRED) throw new IllegalStateException("최소 2대의 자동차가 등록되어야 레이스를 진행할 수 있습니다.");
        }
    }
}
