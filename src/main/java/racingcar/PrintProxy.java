package racingcar;
import java.util.*;


public class PrintProxy {



    public void printResult(Map<String, Integer> map) {


        for (String car : map.keySet()) {

            System.out.print(car + ":");
        }

    }
}
