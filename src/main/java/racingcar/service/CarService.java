package racingcar.service;

import racingcar.repository.CarRepository;
import racingcar.util.Validator;

import java.util.Arrays;

public class CarService {

    private final CarRepository carRepository;
    private final Validator validator;

    public CarService(CarRepository carRepository, Validator validator) {
        this.carRepository = carRepository;
        this.validator = validator;
    }


    public void racing(String input, int attemptCount) {


        validator.validate(input);// 1.검증


        Arrays.stream(splitWithDelimiter(input))
                .forEach(carRepository::save);





    }

    private static String[] splitWithDelimiter(String input) {
        String[] split = input.split(","); // 2. 분리
        return split;
    }
}
