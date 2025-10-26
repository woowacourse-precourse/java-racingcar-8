package racingcar.utils;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.IntStream;

public class RandomNumberGenerator {

    private static final int RANDOM_START = 0;
    private static final int RANDOM_END = 9;

    private RandomNumberGenerator() {
        // 유틸 클래스이므로 인스턴스화 방지
    }

    public static List<Integer> generate(int size) {
        return IntStream.range(0, size)
                .map(i -> generateSingle())
                .boxed()
                .toList();
    }

    private static int generateSingle() {
        return Randoms.pickNumberInRange(RANDOM_START, RANDOM_END);
    }
}
