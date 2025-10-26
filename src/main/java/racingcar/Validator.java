package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Validator {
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
        if (name.length() > 5) {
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
        if (number < 1) {
            throw new IllegalArgumentException();
        }
    }
}
