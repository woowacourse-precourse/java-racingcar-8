package racingcar;

import racingcar.car.Car;

import java.util.List;

public class ListPrinter {
    public static void print(List<String> stringList) {
        for(String str : stringList) {
            System.out.println(str);
        }
    }
}
