package racingcar.view;

public final class InputValidator {

    private InputValidator() {
    }

    // Public methods
    public static int parsePositiveIntOrThrow(String raw, String errorMessage) {
        ensureNotNull(raw, errorMessage);
        String trimmed = trimOrThrowIfEmpty(raw, errorMessage);
        int value = parseIntOrThrow(trimmed, errorMessage);
        ensurePositive(value, errorMessage);
        return value;
    }

    // Private methods
    private static void ensureNotNull(String raw, String errorMessage) {
        if (raw == null) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private static String trimOrThrowIfEmpty(String raw, String errorMessage) {
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(errorMessage);
        }
        return trimmed;
    }

    private static int parseIntOrThrow(String trimmed, String errorMessage) {
        try {
            return Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private static void ensurePositive(int value, String errorMessage) {
        if (value <= 0) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}