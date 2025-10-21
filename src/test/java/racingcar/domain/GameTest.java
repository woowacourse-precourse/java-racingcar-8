package racingcar.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.policy.fake.FixNumberGenerator;
import racingcar.policy.impl.DefaultMovePolicy;
import racingcar.policy.impl.RandomNumberGenerator;

class GameTest {

    public static final int CAN_MOVE = 5;

    @Test
    @DisplayName("게임을 올바르게 생성할 수 있다.")
    void should_create_game_correctly() {
        List<Car> cars = List.of(new Car("car1"), new Car("car2"));
        Game game = new Game(cars, new RandomNumberGenerator(), new DefaultMovePolicy());
        assertNotNull(game);
    }

    @Test
    @DisplayName("게임 생성 시 자동차 리스트가 비어있으면 예외가 발생한다.")
    void should_throw_exception_for_empty_car_list() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Game(List.of(), new RandomNumberGenerator(), new DefaultMovePolicy());
        });
    }

    @Test
    @DisplayName("게임 생성 시, NumberGenerator가 null이면 예외가 발생한다.")
    void should_throw_exception_for_null_number_generator() {
        List<Car> cars = List.of(new Car("car1"), new Car("car2"));
        assertThrows(IllegalArgumentException.class, () -> {
            new Game(cars, null, new DefaultMovePolicy());
        });
    }


    @Test
    @DisplayName("게임 생성 시, MovePolicy가 null이면 예외가 발생한다.")
    void should_throw_exception_for_null_move_policy() {
        List<Car> cars = List.of(new Car("car1"), new Car("car2"));
        assertThrows(IllegalArgumentException.class, () -> {
            new Game(cars, new RandomNumberGenerator(), null);
        });
    }

    @Test
    @DisplayName("게임 진행 시 자동차들이 이동 규칙에 따라 움직인다.")
    void should_move_cars_according_to_move_policy() {
        List<Car> cars = List.of(new Car("car1"), new Car("car2"));
        Game game = new Game(cars, new FixNumberGenerator(CAN_MOVE), new DefaultMovePolicy());
        game.play();
        for (Car car : cars) {
            assertEquals(1, car.position());
        }
    }
}