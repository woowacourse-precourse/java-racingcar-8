package racingcar.View;

import racingcar.Model.Car;

import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class OutputView {
    public static void printMoveStatus(Car car) {
        System.out.println(car.getName() + " : " + "-".repeat(car.getMoveStatus()));
    }
    public static List<Car> checkWinner(List<Car> cars) {
        List<Car> winners = new ArrayList<>();
        int maxMove = 0;

        for(Car car : cars) {
            int move = car.getMoveStatus();

            if(move > maxMove) {
                maxMove = move;
                winners.clear();
                winners.add(car);
            } else if(move == maxMove) {
                winners.add(car);
            }
        }
        return winners;
    }
    public static void printWinners(List<Car> winners) {
        String names = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(", "));
        System.out.println("최종 우승자 : " + names);
    }

}
