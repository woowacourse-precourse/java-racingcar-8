package racingcar.domain;

public class Round {
    private final int totalRound;

    private Round(int totalRound) {
        validateRange(totalRound);
        this.totalRound = totalRound;
    }

    public static Round from(String inputText) {
        validateFormat(inputText);
        return new Round(tryParseInt(inputText));
    }

    private static int tryParseInt(String inputText) {
        try {
            return Integer.parseInt(inputText);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    private static void validateFormat(String inputText) {
        if (inputText == null || inputText.isBlank()) {
            throw new IllegalArgumentException();
        }
    }

    private void validateRange(int totalRound) {
        if (totalRound < 0) {
            throw new IllegalArgumentException();
        }
    }

    public int getTotalRound() {
        return totalRound;
    }
}
