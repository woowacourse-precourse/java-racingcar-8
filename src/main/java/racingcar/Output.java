package racingcar;

import java.util.List;
import java.util.stream.Collectors;

public class Output {

    public static void printMoveResult(Cars cars){

        List<Car> carsList = cars.getCarList();

        carsList.stream().forEach(car -> System.out.println(car.getName()
                    + " : " + "-".repeat(car.getPosition())));

        System.out.println();

    }

    public static void printWinners(List<racingcar2.racingcar.Car> winners){

        String winnerNames = winners.stream()
                .map(racingcar2.racingcar.Car::getName)
                .collect(Collectors.joining(", "));

        System.out.println("최종 우승자 : " + winnerNames);
    }

}
