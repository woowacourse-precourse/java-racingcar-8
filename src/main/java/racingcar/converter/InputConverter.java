package racingcar.converter;

import racingcar.domain.Car;

import java.util.List;

import static racingcar.validator.CarValidate.validateDuplicateCarName;
import static racingcar.validator.GameValidate.validateCarLength;
import static racingcar.validator.InputValidate.validateNotBlank;
import static racingcar.validator.RoundValidate.validatePositiveRound;

public class InputConverter {

    public static List<Car> convertInputToCar(List<String> carNameList) {

        validateCarLength(carNameList);
        validateDuplicateCarName(carNameList);

        return carNameList.stream().map(Car::new).toList();
    }

    public static int convertRoundInputToNumber(String roundInput) {
        validateNotBlank(roundInput, "시도 횟수 입력");

        try {
            int round = Integer.parseInt(roundInput);
            validatePositiveRound(round);
            return round;
        } catch (NumberFormatException e) {
           throw new IllegalArgumentException("시도 횟수는 양수여야 합니다.");
        }
    }
}
