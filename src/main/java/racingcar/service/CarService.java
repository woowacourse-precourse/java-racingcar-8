package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.Messages;
import racingcar.repository.CarRepository;
import racingcar.util.Validator;
import racingcar.view.PrintUtil;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class CarService {

    private final CarRepository carRepository;
    private final Validator validator;
    private final PrintUtil printProxy;


    public CarService(CarRepository carRepository, Validator validator, PrintUtil printProxy) {
        this.carRepository = carRepository;
        this.validator = validator;
        this.printProxy = printProxy;
    }


    public void startRace(String input, int attemptCount) {

        validator.validate(input);// 입력검증
        initAllCars(splitWithDelimiter(input));


        System.out.println(Messages.RESULT_TITLE);
        for (int i = 0; i < attemptCount; i++) {
            moveCarsOnce();
            printResult();
        }
    }


    public void printResult() {
        carRepository.findAllName()
                .stream()
                .forEach(name -> {
                    System.out.print(name + " : ");
                    int distance = carRepository.findDistanceByName(name);
                    PrintUtil.moveDistance(distance);
                });
        System.out.println();
    }

    public void initAllCars(String[] names) {
        Arrays.stream(names) //(,) 로 분리
                .peek(name -> {
                    if (name.length() > 5) {
                        throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
                    }
                })
                .forEach(name -> carRepository.init(name)); // HashMap에 (key : 자동차이름 , value : 거리) 형태로 저장
    }

    private void moveCarsOnce() {

        for (String name : carRepository.findAllName()) {
            int random = Randoms.pickNumberInRange(0, 9);
            if (random < 4) continue; // 4이하면 작업수행 X
            carRepository.save(name);// 4초과 이면 1 증가하는 로직 -> 이름 변경필요
        }
    }

    public List<String> findMaxDistanceCars() {
        return carRepository.findAllMaxCar();
    }

    public static String[] splitWithDelimiter(String input) {
        String[] split = input.split(","); // 2. 분리
        return split;
    }

    public static String joinWithNames(List<String> names) {
        return String.join(",", names);
    }


    public String getFinalWinners() {
        return joinWithNames(findMaxDistanceCars());
    }


    public int findDistanceByName(String name) {
        return carRepository.findDistanceByName(name);
    }

    public Set<String> findAllCarNames() {
        return carRepository.findAllName();
    }




}
