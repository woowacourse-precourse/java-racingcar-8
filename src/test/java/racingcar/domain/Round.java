package racingcar.domain;

public class Round {
    private int totalRound;

    private Round(int totalRound) {
        this.totalRound = totalRound;
        validate();
    }

    public static Round from(String inputText) {
        validate(inputText);
        return new Round(Integer.parseInt(inputText));
    }

    private static int tryParseInt(String inputText) {
        try {
            return Integer.parseInt(inputText);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    private static void validate(String inputText) {
        if (inputText == null) {
            throw new IllegalArgumentException();
        }
        if (inputText.isBlank()) {
            throw new IllegalArgumentException();
        }
    }

    private void validate() {
        if (totalRound < 0) {
            throw new IllegalArgumentException();
        }
    }
}
