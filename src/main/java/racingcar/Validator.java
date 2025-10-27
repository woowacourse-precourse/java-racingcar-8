package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Validator {
    private static final int NAME_LENGTH_THRESHOLD = 5;
    private static final int ROUND_THRESHOLD = 1;

    public void validateCars(String[] names) {
        validateDistinct(names);
        for (String name : names) {
            validateName(name);
        }
    }

    private void validateDistinct(String[] names) {
        List<String> namesToList = new ArrayList<>(Arrays.asList(names));
        long distinctCount = namesToList.stream().distinct().count();
        if (namesToList.size() != distinctCount) {
            throw new IllegalArgumentException();
        }
    }

    private void validateName(String name) {
        if (name.length() > NAME_LENGTH_THRESHOLD) {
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
        if (number < ROUND_THRESHOLD) {
            throw new IllegalArgumentException();
        }
    }
}
