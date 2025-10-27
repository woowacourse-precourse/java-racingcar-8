package racingcar.Utils;

import java.util.List;

public class InputValidator {
    public void validateStepCount(String input) {
        try {
            int stepCount = Integer.parseInt(input);
            validatePositiveInteger(stepCount);

        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Invalid step count input.");
        }
    }

    private void validatePositiveInteger(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException(
                "The number must be a positive integer.");
        }
    }

    public void validateCarNames(String carNames) {
        List<String> nameList = List.of(carNames.split(","));

        for (String name : nameList) {
            validateCarName(name);
        }
        validateDuplicateNames(nameList);
    }

    private void validateDuplicateNames(List<String> carNames) { // 깊이 1
        long totalCount = carNames.size();

        long uniqueCount = carNames.stream()
            .distinct()
            .count();

        if (totalCount != uniqueCount) {
            throw new IllegalArgumentException(
                "[ERROR] Duplicate car names are not allowed.");
        }
    }

    private void validateCarName(String carName) {
        String trimmedCarName = carName.trim();
        if (trimmedCarName.isEmpty() || trimmedCarName.length() > 5) {
            throw new IllegalArgumentException(
                "Car name must be between 1 and 5 characters: " + trimmedCarName);
        }
    }
}
