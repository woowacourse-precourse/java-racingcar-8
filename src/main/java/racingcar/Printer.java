package racingcar;

import java.util.List;

public class Printer {
    public void printGame(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName()+" : " +car.getState());
        }
        System.out.println();
    }

    public void printWinner(List<String> winner) {
        String result = String.join(", ", winner);
        System.out.println("최종 우승자 : "+result);
    }
}
