package racingcar;

import java.util.List;

/**
 * 게임의 결과를 화면에 출력하는 클래스
 */
public class OutputView {

    private static final String RESULT_MESSAGE = "\n실행 결과";
    private static final String WINNER_ANNOUNCEMENT = "최종 우승자 : ";

    /**
     * "실행 결과" 헤더를 출력합니다.
     */
    public static void printResultMessage() {
        System.out.println(RESULT_MESSAGE);
    }

    /**
     * 현재 라운드의 모든 자동차 경주 상태를 출력합니다.
     * @param cars 현재 자동차 목록
     */
    public static void printCurrentRoundResult(List<Car> cars) {
        for (Car car : cars) {
            String position = "-".repeat(car.getPosition());
            System.out.println(car.getName() + " : " + position);
        }
        System.out.println(); // 각 라운드 후 줄바꿈
    }

    /**
     * 최종 우승자 목록을 출력합니다.
     * @param winners 우승자 이름 리스트
     */
    public static void printWinners(List<String> winners) {
        String winnerNames = String.join(", ", winners);
        System.out.println(WINNER_ANNOUNCEMENT + winnerNames);
    }
}