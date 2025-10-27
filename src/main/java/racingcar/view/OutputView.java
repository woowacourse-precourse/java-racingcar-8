package racingcar.view;

import racingcar.model.Car;
import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    private static final String EXECUTION_RESULT_MESSAGE = "\n실행 결과";
    private static final String WINNERS_MESSAGE = "최종 우승자 : ";
    private static final String POSITION_MARKER = "-";
    private static final String ROUND_RESULT = "라운드 결과 ";
    private static final String LEADS_MESSAGE = "현재 선두 : ";
    private static final String NEW_LINE = "\n";
    private static final String DELIMITER_MARKER = ", ";

    public void printGameResultMessage() {
        System.out.println(EXECUTION_RESULT_MESSAGE);
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String carStatus = formatCarStatus(car);
            System.out.println(carStatus);
        }
        System.out.println();
    }

    public void printRoundResultWithRealTime(List<Car> cars, int currentRound, int roundCount) {
        System.out.print(ROUND_RESULT);
        System.out.println(currentRound + "/" + roundCount);
        printRoundResult(cars);
    }

    public void printWinners(List<Car> winners) {
        String winnerNames = winners.stream()
                .map(Car::getName)
                .collect(Collectors.joining(DELIMITER_MARKER));

        System.out.println(WINNERS_MESSAGE + winnerNames);
    }

    public void printLeads(List<Car> cars) {
        String leads = cars.stream()
                .map(Car::getName)
                .collect(Collectors.joining(DELIMITER_MARKER));

        System.out.println(LEADS_MESSAGE + leads + NEW_LINE);
    }


    private String formatCarStatus(Car car) {
        String positionDisplay = POSITION_MARKER.repeat(car.getPosition());
        return car.getName() + " : " + positionDisplay;
    }
}