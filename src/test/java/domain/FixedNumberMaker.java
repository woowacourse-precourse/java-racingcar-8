package domain;

public class FixedNumberMaker implements NumberMaker {
    private final int TEST_NUMBER;

    public FixedNumberMaker(int number) {
        TEST_NUMBER = number;
    }

    @Override
    public int getNumber() {
        return TEST_NUMBER;
    }
}
