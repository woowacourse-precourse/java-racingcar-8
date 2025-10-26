package racingcar.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.Car;
import racingcar.domain.Engine;
import racingcar.domain.FixedLengthTrack;
import racingcar.domain.Track;
import java.util.List;
import racingcar.game.RacingGame;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RacingGameTest {
    private static final Engine ALWAYS_MOVE_ENGINE = () -> true;
    private static final Engine NEVER_MOVE_ENGINE = () -> false;
    private static final String VALID_CAR_NAME = "name";
    private static final Car VALID_CAR = new Car(VALID_CAR_NAME, ALWAYS_MOVE_ENGINE);
    private static final Track VALID_TRACK = new FixedLengthTrack(1);
    private static final int VALID_ATTEMPTS = 1;

    @Nested
    @DisplayName("잘못된 초기 입력 검증")
    class InitializationValidation {

        @ParameterizedTest
        @ValueSource(ints = {0, -1, -2})
        @DisplayName("시도 횟수가 1 미만이면 RacingGame 생성 시 예외가 발생한다")
        void attemptsLessThanOne_throwsException(int invalidAttempts) {
            // Given: VALID_CAR, VALID_TRACK는 정상 값

            // When / Then
            assertThatThrownBy(() ->
                    new RacingGame(List.of(VALID_CAR),
                            VALID_TRACK,
                            invalidAttempts
                    )
            ).isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("중복된 이름의 참가자가 있으면 RacingGame 생성 시 예외가 발생한다")
        void duplicateNames_throwsException() {
            // Given
            Car carWithDuplicateName1 = new Car("woo", NEVER_MOVE_ENGINE);
            Car carWithDuplicateName2 = new Car("woo", NEVER_MOVE_ENGINE);

            // When / Then
            assertThatThrownBy(() ->
                    new RacingGame(
                            List.of(carWithDuplicateName1, carWithDuplicateName2),
                            VALID_TRACK,
                            VALID_ATTEMPTS
                    )
            ).isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    @DisplayName("진행 규칙")
    class PlayBehavior {

        @ParameterizedTest
        @CsvSource( value = {"1, 1", "1, 5", "5, 1"})
        @DisplayName("ready()는 모든 참가자의 lap과 distance를 0으로 초기화한다")
        void ready_resetsAllCarsProgress(int validAttempts, int validTrackLength) {
            // Given: 항상 이동하는 자동차로 게임을 준비하고 1차 ready/play를 통해 변경된 상태 기록을 남긴다
            Car car = new Car(VALID_CAR_NAME, ALWAYS_MOVE_ENGINE); // 항상 이동
            Track track = new FixedLengthTrack(validTrackLength);
            RacingGame game = new RacingGame(
                    List.of(car),
                    track,
                    validAttempts
            );

            game.ready();
            game.play(); // 의도적으로 lap/distance를 0에서 벗어나게 만든다

            int lapAfterPlay = game.getLapOf(VALID_CAR_NAME);
            int distanceAfterPlay = game.getDistanceInLapOf(VALID_CAR_NAME);
            assertThat(lapAfterPlay + distanceAfterPlay).isGreaterThan(0);

            // When: 다시 ready() 호출 (재경기 초기화)
            game.ready();

            // Then: lap/distance가 0으로 돌아와야 한다
            assertThat(game.getLapOf(VALID_CAR_NAME)).isZero();
            assertThat(game.getDistanceInLapOf(VALID_CAR_NAME)).isZero();
        }

        @ParameterizedTest
        @CsvSource( value = {"3, 5", "5, 3", "7, 10", "10, 7"})
        @DisplayName("항상 이동하는 자동차는 attempts 횟수만큼 전진하고, lap/distance는 트랙 길이에 맞게 갱신된다")
        void play_updatesLapAndDistance_perTrackLength(int validAttempts, int validTrackLength) {
            // Given: 항상 전진하는 자동차와 주어진 트랙/시도 횟수로 게임을 준비한다
            Car car = new Car(VALID_CAR_NAME, ALWAYS_MOVE_ENGINE); // 항상 이동
            Track track = new FixedLengthTrack(validTrackLength);
            RacingGame game = new RacingGame(
                    List.of(car),
                    track,
                    validAttempts
            );
            game.ready();

            // When: 게임을 진행한다 (attempts만큼 이동)
            game.play();

            // Then: 누적 이동 결과가 트랙 길이에 따라 lap/distance로 정규화되어야 한다
            int expectedLap = validAttempts / validTrackLength;
            int expectedDistance = validAttempts % validTrackLength;

            int lapAfterPlay = game.getLapOf(VALID_CAR_NAME);
            int distanceAfterPlay = game.getDistanceInLapOf(VALID_CAR_NAME);

            assertThat(lapAfterPlay).isEqualTo(expectedLap);
            assertThat(distanceAfterPlay).isEqualTo(expectedDistance);
        }

        @ParameterizedTest
        @CsvSource( value = {"3, 5", "5, 3", "7, 10", "10, 7"})
        @DisplayName("움직이지 않는 자동차는 attempts가 몇 번이든 lap과 distance가 그대로 유지된다")
        void play_doesNotMoveCarIfEngineBlocks(int validAttempts, int validTrackLength) {
            // Given: 항상 멈춰있는 자동차와 주어진 트랙/시도 횟수로 게임을 준비한다
            Car car = new Car(VALID_CAR_NAME, NEVER_MOVE_ENGINE); // 항상 이동 x
            Track track = new FixedLengthTrack(validTrackLength);
            RacingGame game = new RacingGame(
                    List.of(car),
                    track,
                    validAttempts
            );
            game.ready();

            // When: 게임을 진행한다 (attempts번 이동 시도하더라도 실제 이동 x)
            game.play();

            // Then: lap/distance가 여전히 0이어야 한다
            assertThat(game.getLapOf(VALID_CAR_NAME)).isZero();
            assertThat(game.getDistanceInLapOf(VALID_CAR_NAME)).isZero();
        }

        // 같은 규칙을 검증하지만, lap이 누적 증가하고 distance가 나머지로 정규화되는 예시를 명시적으로 보여주기 위한 테스트
        @Test
        @DisplayName("트랙 길이를 초과할 때마다 lap이 증가하고 distance는 나머지로 정규화된다")
        void play_wrapsDistanceIntoLap() {
            // Given: 트랙 길이 4, 항상 이동하는 자동차, 총 9번 이동 시도
            int trackLength = 4;
            int attempts = 9;
            Car car = new Car(VALID_CAR_NAME, ALWAYS_MOVE_ENGINE); // 항상 이동
            Track track = new FixedLengthTrack(trackLength);

            RacingGame game = new RacingGame(
                    List.of(car),
                    track,
                    attempts
            );
            game.ready();

            // When: 게임 진행
            game.play();

            // Then: lap은 누적 완주 수(몫), distance는 마지막 바퀴 내 위치(나머지)
            int lapAfterPlay = game.getLapOf(VALID_CAR_NAME);        // 기대: 2
            int distanceAfterPlay = game.getDistanceInLapOf(VALID_CAR_NAME); // 기대: 1

            assertThat(lapAfterPlay).isEqualTo(2);
            assertThat(distanceAfterPlay).isEqualTo(1);
        }

    }

    @Nested
    @DisplayName("우승자 판정")
    class WinnerBehavior {

        @ParameterizedTest
        @ValueSource(ints = {1, 3, 5, 7})
        @DisplayName("lap이 더 큰 자동차가 단독 우승자가 된다")
        void singleWinner_whenLapIsHigher(int validAttempts) {
            // Given: fast는 항상 이동하고 slow는 전혀 이동하지 않는다.
            Car fastCar = new Car("fast", ALWAYS_MOVE_ENGINE); // 매 턴 전진
            Car slowCar = new Car("slow", NEVER_MOVE_ENGINE); // 매 턴 전진 x
            RacingGame game = new RacingGame(
                    List.of(fastCar, slowCar),
                    VALID_TRACK,     // VALID_TRACK은 길이 1 트랙으로 시도 횟수만큼 lap이 누적된다.
                    validAttempts);  // 시도 횟수

            game.ready();
            game.play();

            // When
            List<String> winners = game.getWinners();

            // Then: lap이 더 큰 fast만 우승자로 반환된다
            assertThat(winners).containsExactly("fast");
        }

        @ParameterizedTest
        @ValueSource(ints = {1, 3, 5, 7})
        @DisplayName("lap이 동일한 경우 공동 우승자를 입력 순서대로 반환한다")
        void jointWinner_whenLapIsSame(int validAttempts) {
            // Given: 모든 참가자가 항상 이동하는 엔진을 사용하므로 lap이 동일하게 누적된다.
            Car firstCar = new Car("alp", ALWAYS_MOVE_ENGINE); // 매 턴 전진
            Car secondCar = new Car("bra", ALWAYS_MOVE_ENGINE); // 매 턴 전진
            Car thirdCar = new Car("cha", ALWAYS_MOVE_ENGINE); // 매 턴 전진
            RacingGame game = new RacingGame(
                    List.of(firstCar, secondCar, thirdCar),
                    VALID_TRACK,     // VALID_TRACK은 길이 1 트랙으로 시도 횟수만큼 lap이 누적된다.
                    validAttempts);  // 시도 횟수

            game.ready();
            game.play();

            // When
            List<String> winners = game.getWinners();

            // Then: 모두 공동 우승자가 되고, 등록된 순서(alp → bra → cha)를 유지한다
            assertThat(winners).containsExactly("alp", "bra", "cha");
        }
    }
}
