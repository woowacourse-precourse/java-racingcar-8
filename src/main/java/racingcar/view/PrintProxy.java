package racingcar.view;
import java.util.*;


public class PrintProxy {

    private final PrintTarget target;


    public PrintProxy(PrintTarget target) {
        this.target = target;
    }

    public void printResult(Map<String, Integer> map) {

        for (String car : map.keySet()) {
            System.out.print(car + ":");
            target.printCount(map.get(car));
        }
        System.out.println();
    }
}
