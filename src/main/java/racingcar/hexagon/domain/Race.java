package racingcar.hexagon.domain;

public class Race {
    private final Cars cars;
    private final Rounds rounds;

    private Race(Rounds rounds, Cars cars) {
        this.rounds = rounds.copy();
        this.cars = cars.copy();
        assertReady();
    }

    public static Race of(Rounds rounds, Cars cars) {
        return new Race(rounds, cars);
    }

    public void progressRound() {
        rounds.next();
        cars.drive();
    }


    public Cars getWinners() {
        assertFinished();
        return cars.getHasMaxDistance();
    }

    public Cars getCars() {
        return cars.copy();
    }

    public boolean isStarted() {
        return rounds.isStarted();
    }

    public boolean isFinished() {
        return rounds.isFinished();
    }

    public Round getTotalRound() {
        return rounds.getTotalRound();
    }

    public Round getRoundCount() {
        return rounds.getRoundCount();
    }

    public Race copy() {
        return new Race(rounds.copy(), cars.copy());
    }

    private void assertReady() {
        assertNotStarted();
        cars.forEach(this::assertNotMoved);
    }

    private void assertNotStarted() {
        if (rounds.isStarted()) {
            throw new IllegalArgumentException("이미 시작된 라운드 입니다");
        }
    }

    private void assertNotMoved(Car car) {
        if (car.isMoved()) {
            throw new IllegalArgumentException("이미 움직한 차량입니다 :" + car);
        }
    }

    private void assertFinished() {
        if (!isFinished()) {
            throw new IllegalStateException("종료되지 않은 경기입니다");
        }
    }
}
