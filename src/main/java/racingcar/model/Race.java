package racingcar.model;

import java.util.List;
import racingcar.common.policy.MovePolicy;
import racingcar.snapshot.CurrentRaceStatus;

public class Race {

    private final Participants participants;
    private int rounds;

    public Race(Participants participants, int rounds) {
        this.participants = participants;
        this.rounds = rounds;
    }

    public static Race of(List<String> names, int rounds) {
        return null;
    }


    public void proceedOneRound(MovePolicy policy) {

    }

    public boolean hasNextRound() {
        return rounds > 0;
    }


    public CurrentRaceStatus getRaceStatus() {
        return null;
    }
}