package racingcar.racinggame;

import java.util.ArrayList;
import java.util.List;

public class GameResult {

    private final List<SnapShot> snapShots;

    public GameResult() {
        this.snapShots = new ArrayList<>();
    }

    void addSnapShot(SnapShot snapShot) {
        this.snapShots.add(snapShot);
    }
}
