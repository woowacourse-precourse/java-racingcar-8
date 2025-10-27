package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class OutputView {


    public static void printExecutionResultHeader() {
        System.out.println("\n실행 결과");
    }

    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String name = car.getName();
            String positionBars = convertPositionToBars(car.getPosition());
            System.out.println(name + " : " + positionBars);
        }

        System.out.println();
    }

    public static void printWinners(List<String> winnerNames) {
        String winner = "최종 우승자 : ";

        if (winnerNames.size() == 1) {
            winner += winnerNames.get(0);
        } else {
            winner += winnerNames.get(0);

            for (int i = 1; i < winnerNames.size(); i++) {
                winner += ", " + winnerNames.get(i);
            }
        }

        System.out.println(winner);
    }

    private static String convertPositionToBars(int position) {
        String positionToBars = "";
        for (int i = 0; i < position; i++) {
            positionToBars += "-";
        }

        return positionToBars;
    }

    public static void printErrorMessage(String message) {
        System.out.println(message);
    }

}
