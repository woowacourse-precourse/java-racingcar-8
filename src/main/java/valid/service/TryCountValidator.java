package valid.service;


import valid.ErrorMessage;

public final class TryCountValidator {

    private TryCountValidator() { }

    public static int parsePositiveInt(String raw) {
        if (raw == null) {
            throw ErrorMessage.NULL_INPUT.exception();
        }
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw ErrorMessage.EMPTY_INPUT.exception();
        }
        for (int i = 0; i < trimmed.length(); i++) {
            char c = trimmed.charAt(i);
            if (c < '0' || c > '9') {
                throw ErrorMessage.INVALID_TRY_COUNT.exception();
            }
        }
        int value = Integer.parseInt(trimmed);
        if (value <= 0) {
            throw ErrorMessage.NON_POSITIVE_TRY_COUNT.exception();
        }
        return value;
    }
}
