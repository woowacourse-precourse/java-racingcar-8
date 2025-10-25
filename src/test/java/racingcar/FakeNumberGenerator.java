package racingcar;


public class FakeNumberGenerator implements NumberGenerator {
    private final int[] numbers;
    private int idx = 0;

    public FakeNumberGenerator(final int... numbers) {
        this.numbers = numbers;
    }

    @Override
    public int next() {
        int value = numbers[idx % numbers.length];
        idx++;
        return value;
    }
}
