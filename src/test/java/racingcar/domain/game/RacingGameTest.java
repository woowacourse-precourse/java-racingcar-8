package racingcar.domain.game;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.car.Car;
import racingcar.domain.car.Cars;
import racingcar.domain.car.Position;
import racingcar.domain.input.TryCount;
import racingcar.domain.move.MovePolicy;
import racingcar.domain.name.Name;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {
    
    @Test
    @DisplayName("RacingGame play 실행 테스트")
    void playGame() {
        List<Car> carList = Arrays.asList(new Car(new Name("pobi"), new Position(0)));
        Cars cars = new Cars(carList);
        TryCount tryCount = new TryCount("3");
        MovePolicy alwaysMove = new AlwaysMovePolicy();
        
        RacingGame game = new RacingGame(cars, tryCount, alwaysMove);
        game.play();
        
        assertThat(game.getCars().getCars().get(0).getPosition().getValue()).isEqualTo(3);
    }
    
    @Test
    @DisplayName("getWinners 테스트")
    void getWinners() {
        List<Car> carList = Arrays.asList(
                new Car(new Name("pobi"), new Position(3)),
                new Car(new Name("woni"), new Position(1))
        );
        Cars cars = new Cars(carList);
        TryCount tryCount = new TryCount("1");
        MovePolicy neverMove = new NeverMovePolicy();
        
        RacingGame game = new RacingGame(cars, tryCount, neverMove);
        
        assertThat(game.getWinners().get(0).getName().getValue()).isEqualTo("pobi");
    }
    
    static class AlwaysMovePolicy implements MovePolicy {
        @Override
        public boolean shouldMove() {
            return true;
        }
    }
    
    static class NeverMovePolicy implements MovePolicy {
        @Override
        public boolean shouldMove() {
            return false;
        }
    }
}