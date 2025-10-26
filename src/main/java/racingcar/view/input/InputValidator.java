package racingcar.view.input;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.view.input.dto.InputResult;

enum InputValidator {
    CAR_NAME_IS_NOT_EMPTY {
        @Override
        void validate(String carNames, String tryCountStr) {
            if (carNames == null || carNames.trim().isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 공백일 수 없습니다.");
            }
        }
    },

    CAR_NAME_IS_DUPLICATE {
        @Override
        void validate(String carNames, String tryCountStr) {
            List<String> carNameList = parseCarNames(carNames);
            long distinctCount = carNameList.stream().distinct().count();
            if (distinctCount != carNameList.size()) {
                throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다.");
            }
        }
    },

    TRY_COUNT_NUMBER {
        @Override
        void validate(String carNames, String tryCountStr) {
            try {
                int tryCount = Integer.parseInt(tryCountStr);
                if (tryCount <= 0) {
                    throw new IllegalArgumentException("시도 횟수는 1회 이상이어야 합니다.");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
            }
        }
    };

    public static InputResult validateAll(String carNames, String tryCountStr) {
        for (InputValidator validator : InputValidator.values()) {
            validator.validate(carNames, tryCountStr);
        }

        List<String> carNameList = parseCarNames(carNames);
        int tryCount = parseTryCount(tryCountStr);

        return new InputResult(carNameList, tryCount);
    }

    private static List<String> parseCarNames(String carNames) {
        return Arrays.stream(carNames.split(",")).map(String::trim).collect(Collectors.toList());
    }

    private static int parseTryCount(String tryCountStr) {
        return Integer.parseInt(tryCountStr);
    }

    abstract void validate(String carNames, String tryCountStr);
}