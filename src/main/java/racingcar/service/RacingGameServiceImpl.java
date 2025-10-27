package racingcar.service;

import racingcar.domain.*;
import racingcar.service.RacingGameService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RacingGameServiceImpl implements RacingGameService {

    private static final int MIN_NAME_LEN = 1;
    private static final int MAX_NAME_LEN = 5;
    private static final String DELIMITER = ",";
    private static final int SPLIT_KEEP_TRAILING = -1;

    private static final String ERR_EMPTY_NAMES = "자동차 이름이 비어있습니다.";
    private static final String ERR_EMPTY_TOKEN = "빈 이름은 허용되지 않습니다.";
    private static final String ERR_NAME_LENGTH = "이름 길이는 1~5자만 허용됩니다: ";

    private static final String ERR_EMPTY_ATTEMPTS = "시도 횟수가 비어있습니다.";
    private static final String ERR_ATTEMPTS_NOT_NUMBER = "시도 횟수는 정수여야 합니다.";
    private static final String ERR_ATTEMPTS_POSITIVE = "시도 횟수는 1 이상의 정수여야 합니다.";

    @Override
    public List<String> parseNames(final String rawNames) {
        if (rawNames == null || rawNames.trim().isEmpty()) {
            throw new IllegalArgumentException(ERR_EMPTY_NAMES);
        }
        String[] tokens = rawNames.trim().split(DELIMITER, SPLIT_KEEP_TRAILING);

        List<String> names = new ArrayList<>();
        for (String token : tokens) {
            String name = token.trim();
            validateName(name);
            names.add(name);
        }
        return List.copyOf(names);
    }

    private static void validateName(final String name) {
        if (name.isEmpty()) {
            throw new IllegalArgumentException(ERR_EMPTY_TOKEN);
        }
        if (name.length() < MIN_NAME_LEN || name.length() > MAX_NAME_LEN) {
            throw new IllegalArgumentException(ERR_NAME_LENGTH + name);
        }
    }

    @Override
    public int parseAttempts(final String rawAttempts) {
        if (rawAttempts == null) {
            throw new IllegalArgumentException(ERR_EMPTY_ATTEMPTS);
        }
        final String trimmed = rawAttempts.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException(ERR_EMPTY_ATTEMPTS);
        }

        final int value;
        try {
            value = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERR_ATTEMPTS_NOT_NUMBER);
        }

        if (value <= 0) {
            throw new IllegalArgumentException(ERR_ATTEMPTS_POSITIVE);
        }
        return value;
    }

    @Override
    public Cars prepareCars(final List<String> names) {
        if (names == null || names.isEmpty()) {
            throw new IllegalArgumentException("이름 목록이 비어있습니다.");
        }
        final List<Car> cars = new ArrayList<>(names.size());
        for (String name : names) {
            cars.add(new Car(name));
        }
        return Cars.of(cars);
    }

    @Override
    public void runRounds(final Cars cars,
                          final int attempts,
                          final RandomNumberSupplier supplier,
                          final MovePolicy policy) {
        for (int i = 0; i < attempts; i++) {
            RacingRound.play(cars, supplier, policy);
        }
    }

    @Override
    public List<String> determineWinners(final Cars cars) {
        if (cars == null) {
            throw new IllegalArgumentException("cars must not be null");
        }
        int max = 0;
        for (Car c : cars.values()) {
            if (c.position() > max) {
                max = c.position();
            }
        }
        List<String> winners = new ArrayList<>();
        for (Car c : cars.values()) {
            if (c.position() == max) {
                winners.add(c.name());
            }
        }
        return List.copyOf(winners);
    }

}
