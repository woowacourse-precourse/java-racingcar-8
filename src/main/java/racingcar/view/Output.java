package racingcar.view;

import java.util.List;
import racingcar.model.Car;


public class Output {
    public static void printResult(List<List<Car>> snapShot, List<String> winners) {
        System.out.println("실행 결과");

        printSnapShot(snapShot);
        printWinners(winners);
    }


    private static void printSnapShot(List<List<Car>> snapShot) {
        for (List<Car> cars : snapShot) {
            for (Car car : cars) {
                System.out.print(car.getName() + " : ");
                System.out.println("-".repeat(car.getScore()));
            }
            System.out.println();
        }
    }

    private static void printWinners(List<String> winners) {
        System.out.print("최종 우승자 : " + String.join(", ", winners));
    }
}
