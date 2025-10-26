package racingcar.view;

import racingcar.dto.Winners;
import racingcar.model.Car;
import racingcar.model.Cars;

public class Output {

    private static final String CAR_POSITION_BAR = "-";
    private static final String WINNER_NAME_DELIMITER = ", ";

    public static void printCarNamesInputMessage() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public static void printRoundsInputMessage() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public static void printRacingStartMessage() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRoundResult(Cars cars) {
        for (Car car : cars.getCars()) {
            System.out.println(getCarPositionToString(car));
        }
        System.out.println();
    }

    private static String getCarPositionToString(Car car) {
        return car.getName() + " : " + CAR_POSITION_BAR.repeat(car.getPosition());
    }

    public static void printWinners(Winners winners) {
        System.out.println("최종 우승자 : " + getWinnerToString(winners));
    }

    private static String getWinnerToString(Winners winners) {
        return String.join(WINNER_NAME_DELIMITER, winners.winnerNames());
    }
}
