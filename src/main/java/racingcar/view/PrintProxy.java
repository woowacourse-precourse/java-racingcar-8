package racingcar.view;
import racingcar.repository.CarRepository;

import java.util.*;


public class PrintProxy {

    private static final PrintProxy printProxy = new PrintProxy(PrintTarget.getInstance(), CarRepository.getInstance());


    private final PrintTarget target;
    private final CarRepository carRepository;

    public static PrintProxy getInstance() {
        return printProxy;
    }


    private PrintProxy(PrintTarget target, CarRepository carRepository) {
        this.target = target;
        this.carRepository = carRepository;
    }

    public void printResult() {
        System.out.println("실행 결과");

        for (String name : carRepository.findAllName()) {
            if (name.length() > 5) throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            System.out.print(name + " : ");
            int carName = carRepository.findByName(name);
            target.printCount(carName);//target 호출



        }
        System.out.println();
    }
}
