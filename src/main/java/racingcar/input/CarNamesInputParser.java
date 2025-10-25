package racingcar.input;

import racingcar.domain.Cars;

public class CarNamesInputParser {

    private final CarNameValidator carNameValidator;

    public CarNamesInputParser() {
        this.carNameValidator = new CarNameValidator();
    }

    public Cars parse(String carNamesRaw) {

        String[] carNames = carNamesRaw.split(",");
        carNameValidator.validate(carNames);

        return Cars.from(carNames);
    }
}
