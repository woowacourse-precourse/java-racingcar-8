package racingcar.view;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.model.Car;

public class OutputView {

    private static final String WINNER_NAME_ANNOUNCE_DIALOGUE = "최종 우승자 : ";

    private static final String RESULT_ANNOUNCE_DIALOGUE = "실행 결과";

    private OutputView() {
    }

    public static void printWinnerAnnouncement(List<String> winnerNames) {
        String allWinnersNames = winnerNames
            .stream()
            .collect(Collectors.joining(", ", WINNER_NAME_ANNOUNCE_DIALOGUE, ""));
        System.out.println(allWinnersNames);
    }

    public static void printCurrentDistance(List<Car> currentCarDistance) {
        for (Car car : currentCarDistance) {
            String distancePresentedByDash = "-".repeat(Math.max(0, car.getCurrentDistance()));
            String driverNameAndDistance = String.join(" : ", car.getDriverName(),
                distancePresentedByDash);
            System.out.println(driverNameAndDistance);
        }
        System.out.println(System.lineSeparator());
    }

    public static void printResultDialogue() {
        System.out.println(RESULT_ANNOUNCE_DIALOGUE);
    }
}
