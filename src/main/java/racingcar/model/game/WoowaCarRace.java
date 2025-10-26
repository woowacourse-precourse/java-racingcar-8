package racingcar.model.game;

import java.util.Comparator;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.lang.StringBuilder;
import camp.nextstep.edu.missionutils.Randoms;
import racingcar.exception.CarRaceError;
import racingcar.model.utils.CarRaceInputParsing;
import racingcar.view.CarRaceInputView;
import racingcar.view.CarRaceOutputView;
import racingcar.view.dto.CarRaceInputEntered;

/**
 * '우아한형제들'의 '자동차 경주' 게임의 핵심 동작을 정의한다.
 * 동작 흐름: 사용자 입력 -> 게임 조건에 맞게 전처리 -> 게임 시작(전진 또는 후진) -> 우승자 출력
 */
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

    /**
     * ScoreBoard를 Score 기준으로 내림차순 정렬하고,
     * 첫 번째 Entry의 Score(즉, 가장 높은 점수)를 기준으로,
     * 다음 Entry의 Score가 달라지기 전까지,
     * 우승자 명단(winnerNames)에 추가하여 해당 문자열을 반환한다.
     *
     * @return 우승자 명단(winnerNames.toString())
     */
    public String aggregateGameResult() {
        // 우승자(결과)를 저장할 객체를 생성한다.
        StringBuilder winnerNames = new StringBuilder();

        // ScoreBoard를 정렬 가능한 형태로 복사한다.
        List<Map.Entry<String, String>> ScoreBoardList = new ArrayList<>(scoreBoard.entrySet());

        // Score 기준으로 내림차순 정렬한다 (즉, 점수가 높은 자동차 순으로 정렬한다).
        ScoreBoardList.sort(Comparator.comparingInt((Map.Entry<String, String> e) -> e.getValue().length()).reversed());

        // 첫 번째 Entry의 Score의 점수를 저장한다 (즉, 기준값 역할을 수행한다).
        if (ScoreBoardList.isEmpty()) {
            throw new IllegalArgumentException(CarRaceError.EMPTY_INPUT);
        }
        int firstEntryScore = ScoreBoardList.getFirst().getValue().length();

        for (Map.Entry<String, String> entry : ScoreBoardList) {
            if (entry.getValue().length() < firstEntryScore) {
                break;
            }

            if (this.isAtLeastOneString(winnerNames)) {
                winnerNames.append(DELIMITER_OF_NAME);
            }

            winnerNames.append(entry.getKey());
        }

        return winnerNames.toString();
    }

    @Override
    public void RunGame() {
        // 사용자 입력을 받는다.
        CarRaceInputEntered carRaceInputEntered = CarRaceInputView.getInputOfCarRace();

        // 입력 받은 자동차 이름과 시도 횟수를 불러온다.
        String namesOfCarRaceEntered = carRaceInputEntered.namesOfCarRaceEntered();
        int numberOfAttempts = carRaceInputEntered.numberOfAttemptsEntered();

        // 입력을 전처리하여 게임 시작을 준비한다.
        this.scoreBoard = CarRaceInputParsing.preprocessInput(namesOfCarRaceEntered);

        // 주어진 횟수(numberOfAttempts 또는 totalGameRound) 동안 전진 또는 멈춤을 수행한다.
        this.moveForwardOrStop(numberOfAttempts);

        // 수행된 결과를 바탕으로 우승자를 가린다.
        String winnerNames = this.aggregateGameResult();

        // '자동차 경주' 게임의 우승자를 화면(console)에 출력한다.
        CarRaceOutputView.printCarRaceWinner(winnerNames);
    }
}
