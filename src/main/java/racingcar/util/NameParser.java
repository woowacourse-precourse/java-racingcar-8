package racingcar.util;

import java.util.ArrayList;
import java.util.List;

import static racingcar.util.ErrorMessage.*;

public final class NameParser {
    private NameParser() {}

    public static List<String> parseAndValidate(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException(INPUT_REQUIRED);
        }
        Validators.validateNoForeignSeparatorsWhenNoComma(raw);

        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(INPUT_REQUIRED);
        }

        String[] tokens = trimmed.split(",", -1);
        List<String> names = new ArrayList<>();


        for (String token : tokens) {
            Validators.validateNoEmptyToken(token);
            String name = token.trim();
            Validators.validateNameLength(name);
            if(names.contains(name)) {
                throw new IllegalArgumentException("중복된 이름: " + name);
            }
            names.add(name);
        }
        return names;
    }
}
