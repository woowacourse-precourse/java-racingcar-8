package racingcar.domain.game;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.car.Car;
import racingcar.domain.car.CarSnapshot;
import racingcar.domain.common.NumberGenerator;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class GameTest {
    @Test
    @DisplayName("자동차 목록이 비어있으면 예외가 발생한다")
    void createGame_WithEmptyCars_ThrowsException() {
        // given
        List<Car> emptyCars = Collections.emptyList();
        MoveRule moveRule = MoveRule.ofDefault();

        // when & then
        assertThatThrownBy(() -> Game.of(emptyCars, moveRule))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 목록이 비어 있습니다.");
    }

    @Test
    @DisplayName("자동차 목록이 null이면 예외가 발생한다")
    void createGame_WithNullCars_ThrowsException() {
        // given
        List<Car> nullCars = null;
        MoveRule moveRule = MoveRule.ofDefault();

        // when & then
        assertThatThrownBy(() -> Game.of(nullCars, moveRule))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 목록이 비어 있습니다.");
    }

    @Test
    @DisplayName("게임이 정상적으로 생성된다")
    void createGame_WithValidInput_CreatesGame() {
        // given
        List<Car> cars = Arrays.asList(Car.of("car1"), Car.of("car2"));
        MoveRule moveRule = MoveRule.ofDefault();

        // when
        Game game = Game.of(cars, moveRule);

        // then
        assertThat(game).isNotNull();
        assertThat(game.getHistory()).isEmpty();
    }

    @Test
    @DisplayName("라운드를 진행하면 자동차가 이동한다")
    void playRound_MovesCarsByRule() {
        // given
        List<Car> cars = Arrays.asList(Car.of("car1"), Car.of("car2"));
        MoveRule moveRule = MoveRule.ofDefault();

        Game game = Game.of(cars, moveRule);
        NumberGenerator numberGenerator = () -> 5; // 항상 이동하는 조건

        // when
        game.playRound(numberGenerator);

        // then
        assertThat(cars.get(0).getPosition()).isEqualTo(1);
        assertThat(cars.get(1).getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("스냅샷을 기록하면 현재 상태가 히스토리에 추가된다")
    void recordSnapShot_AddsCurrentStateToHistory() {
        // given
        List<Car> cars = Arrays.asList(Car.of("car1"), Car.of("car2"));
        MoveRule moveRule = MoveRule.ofDefault();

        Game game = Game.of(cars, moveRule);

        // 자동차 위치 변경
        NumberGenerator numberGenerator = () -> 5;
        game.playRound(numberGenerator);

        // when
        game.recordSnapShot();

        // then
        List<List<CarSnapshot>> history = game.getHistory();
        assertThat(history).hasSize(1);
        assertThat(history.getFirst()).hasSize(2);
        assertThat(history.getFirst().get(0).getName()).isEqualTo("car1");
        assertThat(history.getFirst().get(0).progress()).isEqualTo("-");
        assertThat(history.getFirst().get(1).getName()).isEqualTo("car2");
        assertThat(history.getFirst().get(1).progress()).isEqualTo("-");
    }

    @Test
    @DisplayName("여러 라운드 후 스냅샷을 기록하면 히스토리에 모두 추가된다")
    void multipleRounds_RecordsAllSnapshots() {
        // given
        List<Car> cars = Arrays.asList(Car.of("car1"), Car.of("car2"));
        MoveRule moveRule = MoveRule.ofDefault();
        Game game = Game.of(cars, moveRule);

        // 첫 번째 라운드
        NumberGenerator moveGenerator = () -> 5;
        game.playRound(moveGenerator);
        game.recordSnapShot();

        // 두 번째 라운드 - car1만 이동
        NumberGenerator mixedGenerator = new NumberGenerator() {
            private int count = 0;
            @Override
            public int pick() {
                return count++ % 2 == 0 ? 5 : 3;
            }
        };
        game.playRound(mixedGenerator);
        game.recordSnapShot();

        // then
        List<List<CarSnapshot>> history = game.getHistory();
        assertThat(history).hasSize(2);

        // 첫 번째 스냅샷 확인
        assertThat(history.get(0).get(0).progress()).isEqualTo("-");
        assertThat(history.get(0).get(1).progress()).isEqualTo("-");

        // 두 번째 스냅샷 확인
        assertThat(history.get(1).get(0).progress()).isEqualTo("--");
        assertThat(history.get(1).get(1).progress()).isEqualTo("-");
    }

    @Test
    @DisplayName("우승자 이름 목록을 정확히 반환한다")
    void winnerNameList_ReturnsCorrectWinners() {
        // given
        Car car1 = Car.of("car1");
        Car car2 = Car.of("car2");
        Car car3 = Car.of("car3");
        List<Car> cars = Arrays.asList(car1, car2, car3);
        MoveRule moveRule = MoveRule.ofDefault();
        Game game = Game.of(cars, moveRule);

        // car1과 car3는 2번 이동, car2는 1번 이동
        NumberGenerator gen1 = () -> 5;
        game.playRound(gen1); // 모두 1칸 이동

        NumberGenerator gen2 = new NumberGenerator() {
            private int count = 0;
            @Override
            public int pick() {
                count++;
                return count == 2 ? 3 : 5; // car2만 이동 안 함
            }
        };
        game.playRound(gen2);

        // when
        List<String> winners = game.winnerNameList();

        // then
        assertThat(winners).hasSize(2);
        assertThat(winners).containsExactlyInAnyOrder("car1", "car3");
    }

    @Test
    @DisplayName("모든 자동차가 같은 위치일 때 모두 우승자로 반환한다")
    void winnerNameList_WhenAllTied_ReturnsAllNames() {
        // given
        List<Car> cars = Arrays.asList(Car.of("car1"), Car.of("car2"), Car.of("car3"));
        MoveRule moveRule = MoveRule.ofDefault();

        Game game = Game.of(cars, moveRule);

        // 모든 자동차가 같은 거리 이동
        NumberGenerator generator = () -> 5;
        game.playRound(generator);

        // when
        List<String> winners = game.winnerNameList();

        // then
        assertThat(winners).hasSize(3);
        assertThat(winners).containsExactlyInAnyOrder("car1", "car2", "car3");
    }

    @Test
    @DisplayName("getHistory는 history의 불변 복사본을 반환한다")
    void getHistory_ReturnsImmutableCopy() {
        // given
        List<Car> cars = Arrays.asList(Car.of("car1"), Car.of("car2"));
        MoveRule moveRule = MoveRule.ofDefault();

        Game game = Game.of(cars, moveRule);

        // 스냅샷 기록
        game.playRound(() -> 5);
        game.recordSnapShot();

        // when
        List<List<CarSnapshot>> history = game.getHistory();

        // then
        assertThatThrownBy(() -> history.add(Collections.emptyList()))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("자동차가 이동하지 않으면 위치는 변하지 않는다")
    void playRound_WhenCarDoesNotMove_PositionRemainsSame() {
        // given
        List<Car> cars = Arrays.asList(Car.of("car1"), Car.of("car2"));
        MoveRule moveRule = MoveRule.ofDefault();

        Game game = Game.of(cars, moveRule);
        NumberGenerator numberGenerator = () -> 3; // 항상 이동하지 않는 조건

        // when
        game.playRound(numberGenerator);

        // then
        assertThat(cars.get(0).getPosition()).isEqualTo(0);
        assertThat(cars.get(1).getPosition()).isEqualTo(0);
    }
}