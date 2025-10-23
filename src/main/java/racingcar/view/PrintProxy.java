package racingcar.view;
import java.util.*;


public class PrintProxy {

    private final PrintTarget target;


    public PrintProxy(PrintTarget target) {
        this.target = target;
    }

    public void printResult(Map<String, Integer> map) {

        for (String car : map.keySet()) {

            System.out.println("자동차이름" + car);
            if (car.length() > 5) throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            System.out.print(car + ":");
            target.printCount(map.get(car));
        }
        System.out.println();
    }
}
