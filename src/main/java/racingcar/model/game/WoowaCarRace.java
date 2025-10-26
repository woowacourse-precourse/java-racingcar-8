package racingcar.model.game;

import java.util.Map;
import camp.nextstep.edu.missionutils.Randoms;
import racingcar.view.CarRaceOutputView;

public class WoowaCarRace extends Games {
    private static final int RANDOM_RANGE_START = 0;
    private static final int RANDOM_RANGE_END = 9;
    private static final int GAME_STARTING_INDEX = 1;
    private static final int MOVING_CONDITION_BOUNDARY = 4;
    private static final String ADDITION_ONE_POINT = "-";
    private static final String DELIMITER_OF_NAME = ", ";

    // '자동차 경주' 게임의 Score Board를 정의한다.
    private Map<String, String> scoreBoard;

    /**
     * 무작위 값이 자동차의 전진 조건을 만족시키는지 확인한다.
     * @param randomValue 무작위 값 (0에서 9 사이의 임의 값)
     * @return 무작위 값이 4 이상인 경우, 전진(true)하고 그렇지 않으면 멈춘다(false).
     */
    private boolean isMovingCondition(final int randomValue) {
        return randomValue >= MOVING_CONDITION_BOUNDARY;
    }

    /**
     * StringBuilder 객체에 적어도 하나 이상의 문자열이 있는지 확인한다.
     *
     * @param stringBuilder StringBuilder 객체
     * @return 적어도 하나 이상의 문자열이 있는 경우 true, 그렇지 않으면 false를 반환한다.
     */
    public boolean isAtLeastOneString(StringBuilder stringBuilder) {
        return !stringBuilder.isEmpty();
    }

    /**
     * 무작위 값을 통한 자동차의 한 번의 행동을 정의한다.
     * @param carName 자동차 이름
     */
    public void takeAStep(final String carName) {
        int randomValue = Randoms.pickNumberInRange(RANDOM_RANGE_START, RANDOM_RANGE_END);

        if (this.isMovingCondition(randomValue)) {
            this.scoreBoard.put(carName, this.scoreBoard.get(carName) + ADDITION_ONE_POINT);
        }

        CarRaceOutputView.printMiddleScore(carName, this.scoreBoard.get(carName));
    }

    /**
     * 주어진 횟수(numberOfAttempts 또는 totalGameRound) 동안 전진 또는 멈춤을 수행한다.
     *
     * @param totalGameRound 총 라운드 수
     */
    public void moveForwardOrStop(final int totalGameRound) {
        // 게임 시작을 알린다.
        CarRaceOutputView.notifyGameStart();

        for (int currentRound = GAME_STARTING_INDEX; currentRound <= totalGameRound; currentRound++) {
            for (String carName : scoreBoard.keySet()) {
                this.takeAStep(carName);
            }
            // 다음 라운드 진행임을 개행으로 알린다.
            CarRaceOutputView.notifyNextRound();
        }
    }
}
