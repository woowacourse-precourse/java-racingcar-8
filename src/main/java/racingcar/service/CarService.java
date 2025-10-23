package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.repository.CarRepository;
import racingcar.util.Validator;
import racingcar.view.PrintProxy;
import racingcar.view.PrintTarget;

import java.util.Arrays;
import java.util.Map;

public class CarService {

    private final CarRepository carRepository;
    private final Validator validator;

    public CarService(CarRepository carRepository, Validator validator) {
        this.carRepository = carRepository;
        this.validator = validator;
    }


    public Map<String, Integer> racing(String input, int attemptCount) {


        validator.validate(input);// 1.검증


        Arrays.stream(splitWithDelimiter(input))
                .forEach(carRepository::save);


        System.out.println("실행 결과");
        for (int i = 0; i < attemptCount; i++) {

            for (String name : carRepository.findAllName()) {

                int random = Randoms.pickNumberInRange(0, 9);

                if (random < 4) continue; // 4이하면 작업수행 X

                carRepository.save(name);

            }
            PrintProxy printProxy = new PrintProxy(new PrintTarget());
            printProxy.printResult(map);
        }



    }

    private static String[] splitWithDelimiter(String input) {
        String[] split = input.split(","); // 2. 분리
        return split;
    }
}
