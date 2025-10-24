package racingcar.racinggame;

import java.util.ArrayList;
import java.util.List;

public class GameResult {

    private final List<SnapShot> snapShots = new ArrayList<>();

    void addSnapShot(SnapShot snapShot) {
        this.snapShots.add(snapShot);
    }

    public List<SnapShot> getSnapShots() {
        return snapShots;
    }

    public List<RacingCar> winer(){
        SnapShot last = snapShots.getLast();
        return last.getMaxPositionCars();
    }
}
