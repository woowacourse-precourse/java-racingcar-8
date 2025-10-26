package racingcar.domain;

public class Round {

    private final int totalRounds;
    private int currentRound = 0;

    public Round(int totalRounds) {
        validate(totalRounds);
        this.totalRounds = totalRounds;
    }

    private void validate(int totalRounds) {
        if (totalRounds <= 0) {
            throw new IllegalArgumentException("라운드 수는 1 이상이어야 합니다.");
        }
    }

    public boolean hasNext() {
        return currentRound < totalRounds;
    }

    public void next() {
        if (!hasNext()) {
            throw new IllegalStateException("모든 라운드를 이미 진행했습니다.");
        }
        currentRound++;
    }
}
