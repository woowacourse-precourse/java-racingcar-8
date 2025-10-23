package racingcar.hexagon.domain;

import static racingcar.hexagon.domain.Round.ZERO;

import java.util.List;

public class Race {
    private final Cars cars;
    private final Round totalRound;
    private Round roundCount = ZERO;

    private Race(Round total, Cars cars) {
        this.totalRound = total;
        this.cars = cars;

        assertReady();
    }

    public static Race of(Round total, Cars cars) {
        return new Race(total, cars);
    }

    public void progressRound() {
        assertNotFinished();
        roundCount = roundCount.increase();
        cars.drive();
    }

    public boolean isFinished() {
        return roundCount.equals(totalRound);
    }

    public List<Car> getWinners() {
        assertFinished();
        return cars.getHasMaxDistance();
    }

    public Cars cars() {
        return cars.copy();
    }

    public Round getTotalRound() {
        return totalRound;
    }

    public Round getRoundCount() {
        return roundCount;
    }

    public Race copy() {
        Race copied = new Race(totalRound, cars.copy());
        copied.roundCount = roundCount;

        return copied;
    }

    private void assertReady() {
        assertNonZeroTotalRound();
        cars.forEach(this::assertNotMoved);
    }

    private void assertNonZeroTotalRound() {
        if (totalRound.equals(ZERO)) {
            throw new IllegalArgumentException("총 라운드는 0일 수 없습니다");
        }
    }

    private void assertNotMoved(Car car) {
        if (car.isMoved()) {
            throw new IllegalArgumentException("이미 움직한 차량입니다 :" + car);
        }
    }

    private void assertNotFinished() {
        if (isFinished()) {
            throw new IllegalStateException("종료된 경기입니다");
        }
    }

    private void assertFinished() {
        if (!isFinished()) {
            throw new IllegalStateException("종료되지 않은 경기입니다");
        }
    }
}
