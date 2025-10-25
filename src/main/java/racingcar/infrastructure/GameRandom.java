package racingcar.infrastructure;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.common.NumberGenerator;

public class GameRandom implements NumberGenerator {

    private final int min;
    private final int max;

    private GameRandom(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("min은 max보다 클 수 없습니다.");
        }
        this.min = min;
        this.max = max;
    }

    @Override
    public int pick() {
        return Randoms.pickNumberInRange(min, max);
    }

    public static GameRandom ofDefault() {
        GameRandom gameRandom = new GameRandom(0, 9);

        return gameRandom;
    }

    public static GameRandom of(int min, int max) {
        GameRandom gameRandom = new GameRandom(min, max);

        return gameRandom;
    }
}