package racingcar.policy.fake;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import racingcar.policy.NumberGenerator;

public class SequenceNumberGenerator implements NumberGenerator {

    private final Queue<Integer> numbers;

    public SequenceNumberGenerator(List<Integer> numbers) {
        this.numbers = new LinkedList<>(numbers);
    }

    @Override
    public int next() {
        return numbers.poll();
    }
}
