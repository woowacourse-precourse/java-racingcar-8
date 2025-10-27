package racingcar.util;

public class InputValidator {

    public static void checkNull(String input, ExceptionMessages message) {
        if (input == null) {
            throw new IllegalArgumentException(ExceptionMessages.ERROR.get() + message.get());
        }
    }

    public static void checkEmpty(String input, ExceptionMessages messages) {
        if (input.trim().isEmpty()) {
            throw new IllegalArgumentException(ExceptionMessages.ERROR.get() + messages.get());
        }
    }
}
