package racingcar.view;

import racingcar.model.Car;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 게임의 실행 결과 및 최종 우승자를 콘솔에 출력합니다.
 */
public class OutputView {

    private static final String EXECUTION_RESULT_HEADER = "\n실행 결과";
    private static final String CAR_STATUS_FORMAT = "%s : %s";
    private static final String POSITION_MARK = "-";
    private static final String WINNER_ANNOUNCEMENT = "최종 우승자 : ";
    private static final String WINNER_DELIMITER = ", ";

    /**
     * "실행 결과" 헤더를 출력합니다.
     */
    public void printExecutionResultHeader() {
        System.out.println(EXECUTION_RESULT_HEADER);
    }

    /**
     * 현재 라운드의 모든 자동차 상태(이름, 위치)를 출력합니다.
     * @param cars 현재 상태의 Car 리스트
     */
    public void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String positionDisplay = POSITION_MARK.repeat(car.getPosition());
            System.out.printf(CAR_STATUS_FORMAT + "%n", car.getName(), positionDisplay);
        }
        System.out.println(); // 라운드 간 구분을 위한 빈 줄
    }

    /**
     * 최종 우승자(들)를 출력합니다.
     * @param winnerNames 우승자 이름 리스트
     */
    public void printWinners(List<String> winnerNames) {
        String winners = String.join(WINNER_DELIMITER, winnerNames);
        System.out.println(WINNER_ANNOUNCEMENT + winners);
    }
}