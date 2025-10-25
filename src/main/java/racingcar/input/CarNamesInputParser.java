package racingcar.input;

import racingcar.domain.Cars;

public class CarNamesInputParser {

    private final CarNameValidator carNameValidator;

    public CarNamesInputParser() {
        this.carNameValidator = new CarNameValidator();
    }

    public Cars parse(String carNamesInputRaw) {

        String[] carNames = carNamesInputRaw.split(",");
        carNameValidator.validate(carNames);

        return Cars.from(carNames);
    }
}
