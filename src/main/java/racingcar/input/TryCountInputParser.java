package racingcar.input;

public class TryCountInputParser {

    public Integer parse(String tryCountInputRaw) {

        Integer tryCount = parseInt(tryCountInputRaw);
        validateRange(tryCount);
        return tryCount;
    }

    private Integer parseInt(String tryCountRaw) {

        try {
            return Integer.parseInt(tryCountRaw);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    private void validateRange(Integer tryCount) {

        if (tryCount < 1 || tryCount > 30) {
            throw new IllegalArgumentException();
        }
    }
}
