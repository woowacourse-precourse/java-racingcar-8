package racingcar.common;

import racingcar.service.util.Converter;
import racingcar.service.util.Parser;

import java.util.List;

public class InputValidation {
    public static List<String> carValid(String cars) {
        if(cars.isEmpty()) {
            throw new IllegalArgumentException(ErrorCode.EMPTY_CAR_INPUT.getErrorMessage());
        }
        else if(!cars.matches(RacingCarConstants.CAR_PATTERN)) {
            throw new IllegalArgumentException(ErrorCode.WRONG_CAR_INPUT.getErrorMessage());
        }

        List<String> carsList = Parser.splitByComma(cars);
        boolean exists = carsList.stream().anyMatch(car->car.length()>5);
        if(exists) {
            throw new IllegalArgumentException(ErrorCode.INVALID_CAR_NAME_LENGTH.getErrorMessage());
        }
        return carsList;
    }

    public static int tryCountValid(String count) {
        if(count.contains(".")) {
            throw new IllegalArgumentException(ErrorCode.WRONG_COUNT_INPUT.getErrorMessage());
        }
        if(Integer.parseInt(count) <= 0) {
            throw new IllegalArgumentException(ErrorCode.EMPTY_COUNT_INPUT.getErrorMessage());
        }
        return Converter.toInt(count);
    }
}