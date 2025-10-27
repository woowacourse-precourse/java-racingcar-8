package racingcar.model;

import java.util.ArrayList;
import java.util.List;

public class RacingGame {

    private final List<Car> racingsCars = new ArrayList<>();
    private Integer round;

    public RacingGame(Integer round) {
        this.round = round;
    }

    public List<Car> getRacingsCars() {
        return racingsCars;
    }

    public void addParticipants(Car participant) {
        this.racingsCars.add(participant);
    }

    public void play() {
        this.racingsCars.forEach(Car::tryAccelerate);
        completeOneRound();
    }

    private void completeOneRound() {
        this.round = this.round - 1;
    }

    public boolean isRoundRemain() {
        return round > 0;
    }
}
