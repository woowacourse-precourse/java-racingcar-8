package racingcar.hexagon.domain;

public class Race {
    private final Cars cars;
    private final Rounds rounds;

    private Race(Rounds rounds, Cars cars) {
        this.rounds = rounds;
        this.cars = cars;
    }

    public static Race init(Rounds rounds, Cars cars) {
        assertReady(rounds, cars);
        return new Race(rounds.copy(), cars.copy());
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

    public boolean isNotFinished() {
        return !rounds.isFinished();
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

    private static void assertReady(Rounds rounds, Cars cars) {
        assertNotStarted(rounds);
        assertEnough(cars);
        cars.forEach(Race::assertNotMoved);
    }

    private static void assertEnough(Cars cars) {
        if (cars.size() < 2) {
            throw new IllegalArgumentException("2대 이상의 차량이 있어야합니다. 입력 수: " + cars.size());
        }
    }

    private static void assertNotStarted(Rounds rounds) {
        if (rounds.isStarted()) {
            throw new IllegalArgumentException("이미 시작된 라운드 입니다" + rounds);
        }
    }

    private static void assertNotMoved(Car car) {
        if (car.isMoved()) {
            throw new IllegalArgumentException("이미 움직한 차량입니다 :" + car);
        }

    }

    private void assertFinished() {
        if (isNotFinished()) {
            throw new IllegalStateException("종료되지 않은 경기입니다");
        }
    }
}
