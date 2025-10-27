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


}
