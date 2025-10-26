package racingcar.utils;

import racingcar.domain.Car;

import java.util.List;

public class Printer {

    public static void printAllCarStatus(List<Car> car) {
        for (Car c : car) {
            System.out.print(c.getName() + " : ");
            for (int j = 0; j < c.getPosition(); j++) {
                System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        System.out.print("최종 우승자 : ");
        System.out.println(String.join(", ", winners));
    }
}
