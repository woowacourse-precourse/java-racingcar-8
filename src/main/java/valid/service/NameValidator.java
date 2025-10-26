package valid.service;


import valid.ErrorMessage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class NameValidator {

    private NameValidator() { }

    public static List<String> parseAndValidate(String rawNames) {
        if (rawNames == null) {
            throw ErrorMessage.NULL_INPUT.exception();
        }
        String trimmed = rawNames.trim();
        if (trimmed.isEmpty()) {
            throw ErrorMessage.EMPTY_INPUT.exception();
        }

        String[] tokens = trimmed.split(",");
        List<String> names = new ArrayList<>();
        for (String token : tokens) {
            String name = token.trim();
            validateSingle(name);
            names.add(name);
        }
        if (names.isEmpty()) {
            throw ErrorMessage.INVALID_CAR_NAME.exception();
        }
        return Collections.unmodifiableList(names);
    }

    private static void validateSingle(String name) {
        if (name.isEmpty()) {
            throw ErrorMessage.EMPTY_CAR_NAME.exception();
        }
        if (name.length() > 5) {
            throw ErrorMessage.CAR_NAME_TOO_LONG.exception();
        }
    }
}