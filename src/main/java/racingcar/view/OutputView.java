package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    private static final String RESULT_HEADER = "\n실행 결과";
    private static final String POSITION_MARK = "-";
    private static final String NAME_POSITION_SEPARATOR = " : ";
    private static final String WINNER_PREFIX = "최종 우승자 : ";
    private static final String WINNER_DELIMITER = ", ";

    public void printResultHeader() {
        System.out.println(RESULT_HEADER);
    }

    public void printRoundResult(Cars cars) {
        List<Car> carList = cars.getCars();
        for (Car car : carList) {
            printCarStatus(car);
        }
        System.out.println();
    }

    private void printCarStatus(Car car) {
        String name = car.getName();
        String position = createPositionDisplay(car.getPosition());
        System.out.println(name + NAME_POSITION_SEPARATOR + position);
    }

    private String createPositionDisplay(int position) {
        return POSITION_MARK.repeat(position);
    }

    public void printWinners(List<Car> winners) {
        String winnerNames = extractWinnerNames(winners);
        System.out.println(WINNER_PREFIX + winnerNames);
    }

    private String extractWinnerNames(List<Car> winners) {
        return winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(WINNER_DELIMITER));
    }
}