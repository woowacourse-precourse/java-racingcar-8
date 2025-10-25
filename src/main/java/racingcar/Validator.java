package racingcar;

public class Validator {
    public void validateName(String name) {
        if(name.length() > 5) {
            throw new IllegalArgumentException();
        }
        if(name.isBlank()) {
            throw new IllegalArgumentException();
        }
    }
}
