package racingcar.domain;

import java.util.List;

public class RandomNumberGenerator {

    public static List<Integer> generate(int size) {

        return java.util.stream.IntStream.range(0, size)
                .map(i -> (int) (Math.random() * 10))
                .boxed()
                .toList();
    }
}
