package racingcar.domain;

import racingcar.exception.ErrorMessage;

import java.util.Arrays;
import java.util.List;

public class CarNames {
    private static final String CAR_NAME_DELIMITER = ",";
    private final List<CarName> names;

    public CarNames(String rawInput) {
        List<String> splitNames = splitInput(rawInput);

        validate(splitNames);

        this.names = splitNames.stream()
                .map(CarName::new)
                .toList();
    }

    public List<CarName> getNames() {
        return names;
    }

    private List<String> splitInput(String rawInput) {
        return Arrays.stream(rawInput.split(CAR_NAME_DELIMITER))
                .toList();
    }

    private void validate(List<String> splitCarNames) {
        if (splitCarNames.isEmpty()) { // 이름이 하나도 없는 경우 (예: ",")
            throw new IllegalArgumentException(ErrorMessage.CAR_LESS_THAN_ONE);
        }
    }

}
