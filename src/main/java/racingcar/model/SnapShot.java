package racingcar.model;

import java.util.List;

public record SnapShot(List<RacingCar> racingCars) {

    public List<RacingCar> getMaxPositionCars() {
        final long maxPosition = getMaxPosition();
        return racingCars.stream().filter(rc -> isSamePosition(rc, maxPosition)).toList();
    }

    private boolean isSamePosition(RacingCar rc, long maxPosition) {
        return rc.getPosition() == maxPosition;
    }

    private long getMaxPosition() {
        long result = 0;
        for (RacingCar racingCar : racingCars) {
            long position = racingCar.getPosition();
            result = Math.max(result, position);
        }
        return result;
    }
}
