package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {

    private static final String RESULT_MESSAGE_HEADER = "\n실행 결과";
    private static final String WINNER_PREFIX = "최종 우승자 : ";
    private static final String POSITION_MARKER = "-";
    private static final String NAME_POSITION_SEPARATOR = " : ";
    private static final String WINNER_DELIMITER = ", ";

    // "실행 결과" 헤더를 출력합니다.
    public static void printResultMessageHeader() {
        System.out.println(RESULT_MESSAGE_HEADER);
    }

    // 한 라운드의 실행 결과를 출력합니다. 예: pobi : -- woni : ---
    public static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String positionString = buildPositionString(car.getPosition());
            System.out.println(car.getName() + NAME_POSITION_SEPARATOR + positionString);
        }
        System.out.println();
    }

    // 현재 위치만큼 "-" 문자열을 생성합니다.
    private static String buildPositionString(int position) {
        return POSITION_MARKER.repeat(position);
    }


    // 최종 우승자 목록을 출력합니다. 예: 최종 우승자 : pobi, jun
    public static void printWinners(List<String> winnerNames) {
        String winners = String.join(WINNER_DELIMITER, winnerNames);
        System.out.println(WINNER_PREFIX + winners);
    }
}
