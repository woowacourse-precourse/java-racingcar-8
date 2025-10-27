package racingcar.service;

import racingcar.service.RacingGameService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RacingGameServiceImpl implements RacingGameService {

    private static final int MIN_NAME_LEN = 1;
    private static final int MAX_NAME_LEN = 5;

    @Override
    public List<String> parseNames(final String rawNames) {
        if (rawNames == null) {
            throw new IllegalArgumentException("자동차 이름이 비어있습니다.");
        }
        final String trimmedAll = rawNames.trim();
        if (trimmedAll.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 비어있습니다.");
        }

        final String[] tokens = trimmedAll.split(",", -1);
        final List<String> names = new ArrayList<>(tokens.length);

        for (String token : tokens) {
            final String name = token.trim();
            validateName(name);
            names.add(name);
        }

        return Collections.unmodifiableList(names);
    }

    private static void validateName(final String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
        }
        final int len = name.length();
        if (len < MIN_NAME_LEN || len > MAX_NAME_LEN) {
            throw new IllegalArgumentException("이름 길이는 1~5자만 허용됩니다: " + name);
        }
    }
}
