package racingcar.domain;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RacingGameTest extends NsTest {
    
    @Test
    @DisplayName("경주 게임을 생성할 수 있다")
    void createRacingGame() {
        // given
        List<Car> carList = Arrays.asList(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        );
        Cars cars = new Cars(carList);
        int totalRounds = 3;
        
        // when
        RacingGame game = new RacingGame(cars, totalRounds);
        
        // then
        assertThat(game.getTotalRounds()).isEqualTo(3);
        assertThat(game.getCurrentRound()).isEqualTo(0);
        assertThat(game.getRemainingRounds()).isEqualTo(3);
        assertThat(game.hasNextRound()).isTrue();
        assertThat(game.isFinished()).isFalse();
    }
    
    @Test
    @DisplayName("시도 횟수가 0 이하면 예외를 발생시킨다")
    void throwExceptionForInvalidRounds() {
        // given
        List<Car> carList = Arrays.asList(new Car(new CarName("pobi")));
        Cars cars = new Cars(carList);
        
        // when & then
        assertThatThrownBy(() -> new RacingGame(cars, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1 이상이어야 합니다.");
        
        assertThatThrownBy(() -> new RacingGame(cars, -1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("시도 횟수는 1 이상이어야 합니다.");
    }
    
    @Test
    @DisplayName("다음 라운드를 진행할 수 있다")
    void playNextRound() {
        assertRandomNumberInRangeTest(
            () -> {
                // given
                List<Car> carList = Arrays.asList(
                        new Car(new CarName("pobi")),
                        new Car(new CarName("woni"))
                );
                Cars cars = new Cars(carList);
                RacingGame game = new RacingGame(cars, 2);
                
                // when
                game.playNextRound();
                
                // then
                assertThat(game.getCurrentRound()).isEqualTo(1);
                assertThat(game.getRemainingRounds()).isEqualTo(1);
                assertThat(game.hasNextRound()).isTrue();
                assertThat(game.isFinished()).isFalse();
            },
            4, 4
        );
    }
    
    @Test
    @DisplayName("모든 라운드를 완료할 수 있다")
    void completeAllRounds() {
        assertRandomNumberInRangeTest(
            () -> {
                // given
                List<Car> carList = Arrays.asList(
                        new Car(new CarName("pobi")),
                        new Car(new CarName("woni"))
                );
                Cars cars = new Cars(carList);
                RacingGame game = new RacingGame(cars, 2);
                
                // when
                game.playNextRound();
                game.playNextRound();
                
                // then
                assertThat(game.getCurrentRound()).isEqualTo(2);
                assertThat(game.getRemainingRounds()).isEqualTo(0);
                assertThat(game.hasNextRound()).isFalse();
                assertThat(game.isFinished()).isTrue();
            },
            4, 4, 4, 4
        );
    }
    
    @Test
    @DisplayName("완료되지 않은 게임에서 결과를 가져오면 예외를 발생시킨다")
    void throwExceptionWhenGettingResultBeforeCompletion() {
        // given
        List<Car> carList = Arrays.asList(new Car(new CarName("pobi")));
        Cars cars = new Cars(carList);
        RacingGame game = new RacingGame(cars, 2);
        
        // when & then
        assertThatThrownBy(() -> game.getResult())
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("경주가 아직 완료되지 않았습니다.");
    }
    
    @Test
    @DisplayName("완료된 게임에서 결과를 가져올 수 있다")
    void getResultAfterCompletion() {
        assertRandomNumberInRangeTest(
            () -> {
                // given
                List<Car> carList = Arrays.asList(
                        new Car(new CarName("pobi")),
                        new Car(new CarName("woni"))
                );
                Cars cars = new Cars(carList);
                RacingGame game = new RacingGame(cars, 1);
                
                // when
                game.playNextRound();
                RaceResult result = game.getResult();
                
                // then
                assertThat(result).isNotNull();
                assertThat(result.getWinners()).isNotEmpty();
            },
            4, 4
        );
    }
    
    @Test
    @DisplayName("더 이상 진행할 라운드가 없을 때 라운드를 진행하면 예외를 발생시킨다")
    void throwExceptionWhenPlayingRoundAfterCompletion() {
        // given
        List<Car> carList = Arrays.asList(new Car(new CarName("pobi")));
        Cars cars = new Cars(carList);
        RacingGame game = new RacingGame(cars, 1);
        
        // when
        game.playNextRound();
        
        // then
        assertThatThrownBy(() -> game.playNextRound())
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("더 이상 진행할 라운드가 없습니다.");
    }
    
    @Override
    public void runMain() {
        // 테스트용 메인 메서드
    }
}
