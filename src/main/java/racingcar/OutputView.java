package racingcar;

import java.util.List;

public class OutputView {

    private static final String POSITION_MARKER = "-";
    private static final String NAME_POSITION_SEPARATOR = " : ";
    private static final String WINNER_SEPARATOR = ", ";

    public void printResultHeader() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            printCarPosition(car);
        }
        System.out.println();
    }

    private void printCarPosition(Car car) {
        String position = generatePositionString(car.getPosition());
        System.out.println(car.getName() + NAME_POSITION_SEPARATOR + position);
    }

    private String generatePositionString(int position) {
        return POSITION_MARKER.repeat(position);
    }

    public void printWinners(List<String> winners) {
        String winnersString = String.join(WINNER_SEPARATOR, winners);
        System.out.println("최종 우승자 : " + winnersString);
    }
}