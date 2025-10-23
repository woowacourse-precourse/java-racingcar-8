package racingcar.domain;

public class RacingCarSnapshot {
    private final RacingCarName carName;
    private final int distance;

    private RacingCarSnapshot(RacingCarName carName, int distance) {
        this.carName = carName;
        this.distance = distance;
    }

    public static RacingCarSnapshot from(RacingCar racingCar) {
        return new RacingCarSnapshot(racingCar.showCarName(), racingCar.showMoveDistance());
    }

    public RacingCarName getCarName() {
        return carName;
    }

    public int getDistance() {
        return distance;
    }
}
