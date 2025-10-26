package racingcar.model;

public class TryCount {
    private final int count;

    public TryCount(String input) {
        validate(input);
        this.count = Integer.parseInt(input);
    }

    public int getCount() {
        return count;
    }

    private void validate(String input) {
        try {
            int number = Integer.parseInt(input);
            if (number <= 0) {
                throw new IllegalArgumentException("1 미만 불가");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 가능");
        }
    }

}
