package validation;

public class GameValidation {
    public void isPossibleRound(String round) {
        for (char c : round.toCharArray()) {
            if (!Character.isDigit(c)) {
                throw new IllegalArgumentException("Round number " + round + " is invalid");
            }
        }
    }
}
