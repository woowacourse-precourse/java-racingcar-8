package racingcar.model.game;

public class WoowaCarRace extends Games {
    private static final int RANDOM_RANGE_START = 0;
    private static final int RANDOM_RANGE_END = 9;
    private static final int GAME_STARTING_INDEX = 1;
    private static final int MOVING_CONDITION_BOUNDARY = 4;
    private static final String ADDITION_ONE_POINT = "-";
    private static final String DELIMITER_OF_NAME = ", ";

    /**
     * 무작위 값이 자동차의 전진 조건을 만족시키는지 확인한다.
     * @param randomValue 무작위 값 (0에서 9 사이의 임의 값)
     * @return 무작위 값이 4 이상인 경우, 전진(true)하고 그렇지 않으면 멈춘다(false).
     */
    private boolean isMovingCondition(final int randomValue) {
        return randomValue >= MOVING_CONDITION_BOUNDARY;
    }
}
