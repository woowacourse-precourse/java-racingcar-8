package racingcar.hexagon.domain;

import static racingcar.hexagon.domain.Round.ZERO;

import java.util.Objects;
import java.util.StringJoiner;

public class Rounds {
    private final Round totalRound;
    private Round roundCount;

    public static Rounds of(long totalRound) {
        Round total = Round.of(totalRound);
        Rounds rounds = new Rounds(total, Round.ZERO);
        rounds.assertNonZeroTotalRound();

        return rounds;
    }

    private Rounds(Round totalRound, Round roundCount) {
        this.totalRound = totalRound;
        this.roundCount = roundCount;
    }

    private void assertNonZeroTotalRound() {
        if (totalRound.equals(ZERO)) {
            throw new IllegalArgumentException("총 라운드는 0일 수 없습니다");
        }
    }

    public boolean isStarted() {
        return !roundCount.equals(ZERO);
    }

    public boolean isFinished() {
        return roundCount.equals(totalRound);
    }

    public void next() {
        assertNotFinished();
        roundCount = roundCount.increase();
    }

    public Round getTotalRound() {
        return totalRound;
    }

    public Round getRoundCount() {
        return roundCount;
    }

    private void assertNotFinished() {
        if (isFinished()) {
            throw new IllegalStateException("이미 종료된 라운드입니다");
        }
    }

    public Rounds copy() {
        return new Rounds(totalRound, roundCount);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Rounds rounds = (Rounds) o;
        return Objects.equals(totalRound, rounds.totalRound) && Objects.equals(roundCount,
                rounds.roundCount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(totalRound, roundCount);
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Rounds.class.getSimpleName() + "[", "]")
                .add("totalRound=" + totalRound)
                .add("roundCount=" + roundCount)
                .toString();
    }
}
