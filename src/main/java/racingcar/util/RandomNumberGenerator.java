package racingcar.util;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.stream.Stream;
import java.util.List;

public class RandomNumberGenerator {
    private static final int MIN_RANDOM_VALUE = 0;
    private static final int MAX_RANDOM_VALUE = 9;

    public List<Integer> generateRandomValues(int count) {
        return Stream.generate(this::generateRandomValue)
                .limit(count)
                .toList();
    }

    private int generateRandomValue() {
        return Randoms.pickNumberInRange(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
    }
}