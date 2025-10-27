package racingcar;

class RandomNumberGeneratorForTests implements RandomNumberGenerator {
    private final int[] values;
    private int idx = 0;

    RandomNumberGeneratorForTests(int... values) {
        this.values = values;
    }

    @Override
    public int getRandomInt() {
        if (idx >= values.length) {
            throw new IllegalStateException("no more values");
        }
        return values[idx++];
    }
}
