package racingcar.model;

import java.util.List;
import racingcar.common.exception.ErrorMessage;
import racingcar.common.policy.MovePolicy;
import racingcar.snapshot.CurrentRaceStatus;

public class Race {

    private final Participants participants;
    private int rounds;

    public Race(final Participants participants, final int rounds) {
        this.participants = participants;
        this.rounds = rounds;
    }

    public static Race of(final Participants participants, final int rounds) {
        validateRoundNumber(rounds);
        return new Race(participants, rounds);
    }

    private static void validateRoundNumber(final int rounds) {
        if (rounds <= 0) {
            throw new IllegalArgumentException(ErrorMessage.ROUNDS_MUST_BE_POSITIVE.getMessage());
        }
    }

    public void proceedOneRound(MovePolicy policy) {
        if (!hasNextRound()) {
            return;
        }
        participants.moveAll(policy);
        rounds--;
    }

    public boolean hasNextRound() {
        return rounds > 0;
    }

    public CurrentRaceStatus getRaceStatus() {
        return new CurrentRaceStatus(participants.getRaceStatus());
    }

    public List<String> winners() {
        return participants.getWinner();
    }
}