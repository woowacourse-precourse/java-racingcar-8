package racingcar.view;

import racingcar.domain.Car;
import java.util.List;
// 자동차 경주 게임 실행을 위한 메인 클래스
// 게임 결과를 출력하는 뷰 클래스

    // 프로그램 시작점
public class OutputView {
    private static final String EXECUTION_RESULT_MESSAGE = "실행 결과";
    private static final String WINNER_MESSAGE_PREFIX = "최종 우승자 : ";
    private static final String WINNER_DELIMITER = ", ";
    // 각 라운드의 자동차 상태를 출력
    private static final String POSITION_DELIMITER = " : ";

    public static void printRoundResult(List<Car> cars) {
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            System.out.println(car.getName() + POSITION_DELIMITER + car.getPositionDisplay());
        }
        System.out.println();
    // 최종 우승자를 출력
    }

    public static void printWinners(List<String> winners) {
        String result = String.join(WINNER_DELIMITER, winners);
        System.out.println(WINNER_MESSAGE_PREFIX + result);
    // 실행 결과 메시지 출력
    }

    public static void printExecutionResult() {
        System.out.println();
        System.out.println(EXECUTION_RESULT_MESSAGE);
    }
}

