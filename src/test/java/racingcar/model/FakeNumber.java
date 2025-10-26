package racingcar.model;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FakeNumber implements NumberGenerator {

    private final Queue<Integer> numbers;

    public FakeNumber(List<Integer> numbers) {
        this.numbers = new LinkedList<>(numbers);
    }

    @Override
    public int pickNumber() {
        return numbers.poll();
    }
}
