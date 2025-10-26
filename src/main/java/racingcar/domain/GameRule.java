package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class GameRule {
    private static final int MAX_NAME_LENGTH = 5;

    public void validateCarName(String name) {
        if (name.trim().isEmpty() || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException();
        }
    }

    public int parseAndValidateRounds(String roundsString) {
        int rounds;

        try {
            rounds = Integer.parseInt(roundsString);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }

        if (rounds < 0) {
            throw new IllegalArgumentException();
        }

        return rounds;
    }

    public boolean canMove() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }
}
