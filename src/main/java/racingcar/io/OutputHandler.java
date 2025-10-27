package racingcar.io;

import java.util.List;

/**
 * 게임 결과를 출력하는 클래스
 * 각 라운드 결과와 최종 우승자를 출력한다.
 */
public class OutputHandler {

    private static final String POSITION_SYMBOL = "-";
    private static final String CAR_POSITION_FORMAT = "%s : %s";
    private static final String WINNER_FORMAT = "최종 우승자 : %s";
    private static final String GAME_START_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String ATTEMPT_COUNT_MESSAGE = "시도할 횟수는 몇 회인가요?";
    private static final String EXECUTION_RESULT_MESSAGE = "\n실행 결과";

    /**
     * 자동차 이름과 위치를 출력 형식으로 포맷팅합니다.
     *
     * @param carName  자동차 이름
     * @param position 자동차 위치 (전진한 횟수)
     * @return 포맷팅된 자동차 위치 문자열 (예: "pobi : ---")
     */
    public static String carPosition(String carName, int position) {
        String positionString = POSITION_SYMBOL.repeat(position);
        return String.format(CAR_POSITION_FORMAT, carName, positionString);
    }

    /**
     * 우승자 목록을 출력 형식으로 포맷팅합니다.
     *
     * @param winners 우승자 이름 목록
     * @return 포맷팅된 우승자 문자열 (예: "최종 우승자 : pobi, jun")
     */
    public static String winners(List<String> winners) {
        String winnerString = String.join(", ", winners);
        return String.format(WINNER_FORMAT, winnerString);
    }

    /**
     * 라운드 결과를 출력 형식으로 포맷팅합니다.
     *
     * @param carPositions 자동차 위치 문자열 목록
     * @return 포맷팅된 라운드 결과 문자열
     */
    public static String roundResult(List<String> carPositions) {
        return String.join("\n", carPositions) + "\n\n";
    }

    /**
     * 게임 메시지를 반환합니다.
     *
     * @param messageType 메시지 타입 (GAME_START, ATTEMPT_COUNT, EXECUTION_RESULT)
     * @return 해당 메시지
     */
    public static String message(String messageType) {
        if (messageType == null) {
            return "";
        }

        return switch (messageType) {
            case "GAME_START" -> GAME_START_MESSAGE;
            case "ATTEMPT_COUNT" -> ATTEMPT_COUNT_MESSAGE;
            case "EXECUTION_RESULT" -> EXECUTION_RESULT_MESSAGE;
            default -> "";
        };
    }
}
