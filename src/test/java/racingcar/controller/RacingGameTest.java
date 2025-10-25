package racingcar.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class RacingGameTest {

    @Nested
    @DisplayName("잘못된 초기 입력 검증")
    class InitializationValidation {

        @Test
        @DisplayName("시도 횟수가 1 미만이면 RacingGame 생성 시 예외가 발생한다")
        void attemptsLessThanOne_throwsException() {

        }

        @Test
        @DisplayName("중복된 이름의 참가자가 있으면 RacingGame 생성 시 예외가 발생한다")
        void duplicateNames_throwsException() {

        }
    }

    @Nested
    @DisplayName("진행 규칙")
    class PlayBehavior {

        @Test
        @DisplayName("ready()는 모든 참가자의 lap과 distance를 0으로 초기화한다")
        void ready_resetsAllCarsProgress() {

        }

        @Test
        @DisplayName("항상 이동하는 자동차는 attempts 횟수만큼 전진하고, lap/distance는 트랙 길이에 맞게 갱신된다")
        void play_updatesLapAndDistance_perTrackLength() {

        }

        @Test
        @DisplayName("움직이지 않는 자동차는 attempts가 몇 번이든 lap과 distance가 그대로 유지된다")
        void play_doesNotMoveCarIfEngineBlocks() {

        }

        @Test
        @DisplayName("트랙 길이를 초과할 때마다 lap이 증가하고 distance는 나머지로 정규화된다")
        void play_wrapsDistanceIntoLap() {

        }

    }

    @Nested
    @DisplayName("우승자 판정")
    class WinnerBehavior {


        @Test
        @DisplayName("lap이 더 큰 자동차가 단독 우승자가 된다")
        void singleWinner_whenLapIsHigher() {

        }


        @Test
        @DisplayName("lap이 동일한 경우 공동 우승자를 입력 순서대로 반환한다")
        void jointWinner_whenLapIsSame() {

        }
    }
}
