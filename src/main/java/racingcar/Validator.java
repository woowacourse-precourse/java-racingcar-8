package racingcar;

public class Validator {
    public void validateName(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException();
        }
        if (name.isBlank()) {
            throw new IllegalArgumentException();
        }
    }

    public void validateRoundNumber(String roundNumber) {
        try {
            int roundInt = Integer.parseInt(roundNumber);
            validatePositive(roundInt);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    private void validatePositive(int number) {
        if(number < 1) {
            throw new IllegalArgumentException();
        }
    }
}
