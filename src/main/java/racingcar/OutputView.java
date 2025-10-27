package racingcar;

import java.util.List;

public class OutputView {
    private final String ROUND_RESULT_MESSAGE = "실행 결과";
    private final String CHAMPION_MESSAGE = "최종 우승자 : ";

    public void printRoundResult(List<Car> cars) {
        System.out.println(ROUND_RESULT_MESSAGE);
        for (Car car : cars) {
            String positionToString = "-".repeat(car.getPosition());
            System.out.println(car.getName() + " : " + positionToString);
        }
        System.out.println();
    }

    public void printChampion(List<Car> championCars) {
        System.out.print(CHAMPION_MESSAGE);
        String results = String.join(", ",
            championCars.stream()
                .map(Car::getName)
                .toList()
        );
        System.out.println(results);
        
    }
}
