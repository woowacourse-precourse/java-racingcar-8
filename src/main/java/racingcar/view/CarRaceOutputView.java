package racingcar.view;

/**
 * '자동차 경주' 게임의 출력 화면을 정의한다.
 */
public abstract class CarRaceOutputView {
    private static final String CAR_RACE_WINNER = "최종 우승자 : ";
    private static final String GAME_START = "실행 결과";

    /**
     * '자동차 경주' 게임의 시작을 알린다.
     */
    public static void notifyGameStart() {
        System.out.println(GAME_START);
    }

    /**
     * '자동차 경주' 게임의 중간 점수를 출력한다.
     * @param carName 자동차 이름
     * @param score 현재 점수
     */
    public static void printMiddleScore(String carName, String score) {
        System.out.println(carName + " : " + score);
    }

    /**
     * '자동차 경주'의 다음 라운드는 개행으로 구분한다.
     */
    public static void notifyNextRound() {
        System.out.println();
    }

    /**
     * '자동차 경주' 게임의 우승자를 출력한다 (우승자는 한 명 이상일 수 있음).
     * @param winnerNames 우승자 이름
     */
    public static void printCarRaceWinner(String winnerNames) {
        System.out.println(CAR_RACE_WINNER + winnerNames);
    }
}