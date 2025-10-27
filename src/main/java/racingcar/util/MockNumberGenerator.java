package racingcar.util;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class MockNumberGenerator implements RandomNumberGeneratorInterface{

    private final Queue<Integer> values;

    public MockNumberGenerator(List<Integer> values) {
        this.values = new LinkedList<>(values);
    }

    public MockNumberGenerator(Integer... values) {
        this(Arrays.asList(values));
    }

    @Override
    public int generate() {
        if (values.isEmpty()) {
            throw new IllegalStateException("Mock 값이 모두 소진되었습니다. generate()가 너무 많이 호출되었습니다.");
        }
        return values.poll();
    }
}
