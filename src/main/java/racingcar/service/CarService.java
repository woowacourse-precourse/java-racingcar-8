package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.repository.CarRepository;
import racingcar.util.Validator;

import java.util.Arrays;
import java.util.List;

public class CarService {

    private static final CarService carService = new CarService(CarRepository.getInstance(), Validator.getInstance());

    private final CarRepository carRepository;
    private final Validator validator;


    private CarService(CarRepository carRepository, Validator validator) {
        this.carRepository = carRepository;
        this.validator = validator;
    }

    public static CarService getInstance() {
        return carService;
    }

    public void racing(String input, int attemptCount) {

        validator.validate(input);// 1.검증
        Arrays.stream(splitWithDelimiter(input))
                .forEach(name -> carRepository.init(name));


        System.out.println("실행 결과");
        for (int i = 0; i < attemptCount; i++) {


            for (String name : carRepository.findAllName()) {

                int random = Randoms.pickNumberInRange(0, 9);

                if (random < 4) continue; // 4이하면 작업수행 X

                carRepository.save(name);// 4초과 이면 1 증가하는 로직 -> 이름 변경필요

            }
        }



    }

    public String allMaxDistanceCarsWithDelimiter() {
        List<String> list = carRepository.findAllMaxCar();
        return String.join(",", list);
    }

    private static String[] splitWithDelimiter(String input) {
        String[] split = input.split(","); // 2. 분리
        return split;
    }



}
