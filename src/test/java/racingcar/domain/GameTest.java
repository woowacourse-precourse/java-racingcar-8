package racingcar.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.policy.impl.DefaultMovePolicy;
import racingcar.policy.impl.RandomNumberGenerator;

class GameTest {

    @Test
    @DisplayName("게임을 올바르게 생성할 수 있다.")
    void should_create_game_correctly() {
        List<Car> cars = List.of(new Car("car1"), new Car("car2"));
        Game game = new Game(cars, new RandomNumberGenerator(), new DefaultMovePolicy());
        assertNotNull(game);
    }

}