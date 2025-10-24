package racingcar.model;

public class FakeNumber implements NumberGenerator {
    private final int number;

    public FakeNumber(int number) {
        this.number = number;
    }

    @Override
    public int pickNumber() {
        return number;
    }
}
