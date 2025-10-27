package racingcar.view;

import java.util.*;
import racingcar.model.Car;
import racingcar.model.Cars;

public class ResultView {
    public static void printHeader() {
        System.out.println("실행 결과");
    }

    public static void printRound(Cars cars){
        for (Car car : cars.values()){
            System.out.println(LineFormatter.one(car));
        }
        System.out.println();
    }

    public static void printWinners(List<String> names) {
        System.out.println("최종 우승자 : " + String.join(",",names));

    }
}
