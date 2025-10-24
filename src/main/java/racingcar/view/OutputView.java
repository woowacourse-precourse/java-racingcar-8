package racingcar.view;

import java.util.List;
import racingcar.domain.Car;

public class OutputView {

    private static final String RESULT_MESSAGE_HEADER = "\n실행 결과";
    private static final String WINNER_PREFIX = "최종 우승자 : ";
    private static final String POSITION_MARKER = "-";
    private static final String NAME_POSITION_SEPARATOR = " : ";
    private static final String WINNER_DELIMITER = ", ";


    /**
     * "실행 결과" 헤더를 출력합니다.
     */
    public static void printResultMessageHeader() {
        System.out.println(RESULT_MESSAGE_HEADER);
    }

    /**
     * 한 라운드의 실행 결과를 출력합니다. 예: pobi : -- woni : ---
     */
    public static void printRoundResult(List<Car> cars) {
        // TODO:
        // 1. cars 리스트를 순회 (depth 1)
        // 2. 각 Car에 대해 buildPositionString(car.getPosition()) 호출 (depth 2)
        // 3. "이름 : 위치" 형식으로 출력 (depth 2)
        // 4. 각 라운드 결과 후 빈 줄 추가
    }

    /**
     * 현재 위치만큼 "-" 문자열을 생성합니다.
     */
    private static String buildPositionString(int position) {
        // TODO:
        // 1. POSITION_MARKER.repeat(position) 사용
        return ""; // 임시 반환
    }

    /**
     * 최종 우승자 목록을 출력합니다. 예: 최종 우승자 : pobi, jun
     */
    public static void printWinners(List<String> winnerNames) {
        // TODO:
        // 1. String.join(WINNER_DELIMITER, winnerNames) 사용
        // 2. WINNER_PREFIX와 조합하여 출력
    }
}
