package racingcar.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.policy.fake.FixNumberGenerator;
import racingcar.policy.impl.DefaultMovePolicy;
import racingcar.policy.impl.RandomNumberGenerator;

class GameTest {

    public static final int CAN_MOVE = 5;
    public static final int CANNOT_MOVE = 2;
    public static final int REPEAT_TIMES = 3;
    public static final String CAR_1 = "car1";
    public static final String CAR_2 = "car2";
    public static final List<Car> CARS = List.of(new Car(CAR_1), new Car(CAR_2));


    @BeforeEach
    void setUp() {
        for (Car car : CARS) {
            car.resetPosition();
        }
    }

    @Test
    @DisplayName("게임을 올바르게 생성할 수 있다.")
    void should_create_game_correctly() {
        Game game = new Game(CARS, new RandomNumberGenerator(), new DefaultMovePolicy());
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
        assertThrows(IllegalArgumentException.class, () -> {
            new Game(CARS, null, new DefaultMovePolicy());
        });
    }


    @Test
    @DisplayName("게임 생성 시, MovePolicy가 null이면 예외가 발생한다.")
    void should_throw_exception_for_null_move_policy() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Game(CARS, new RandomNumberGenerator(), null);
        });
    }

    @Test
    @DisplayName("게임 진행 시 자동차들이 이동 규칙에 따라 움직인다.")
    void should_move_cars_according_to_move_policy() {
        Game game = new Game(CARS, new FixNumberGenerator(CAN_MOVE), new DefaultMovePolicy());
        game.play();
        for (Car car : CARS) {
            assertEquals(1, car.position());
        }
    }

    @Test
    @DisplayName("게임 진행 시 자동차들이 이동 규칙에 따라 움직이지 않는다.")
    void should_not_move_cars_when_move_policy_not_met() {
        Game game = new Game(CARS, new FixNumberGenerator(CANNOT_MOVE), new DefaultMovePolicy());
        game.play();
        for (Car car : CARS) {
            assertEquals(0, car.position());
        }
    }

    @Test
    @DisplayName("게임을 여러 번 반복할 수 있다.")
    void should_repeat_game_multiple_times() {
        Game game = new Game(CARS, new FixNumberGenerator(CAN_MOVE), new DefaultMovePolicy());
        game.repeat(REPEAT_TIMES);
        for (Car car : CARS) {
            assertEquals(REPEAT_TIMES, car.position());
        }
    }

    @Test
    @DisplayName("게임 진행 횟수는 1 이상의 정수여야 한다.")
    void should_throw_exception_for_invalid_repeat_times() {
        Game game = new Game(CARS, new FixNumberGenerator(CAN_MOVE), new DefaultMovePolicy());
        assertThrows(IllegalArgumentException.class, () -> {
            game.repeat(0);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            game.repeat(-1);
        });
    }


    @Test
    @DisplayName("게임 스냅샷은 자동차 이름과 위치를 올바르게 반환한다.")
    void should_return_correct_snapshot() {
        Game game = new Game(CARS, new FixNumberGenerator(CAN_MOVE), new DefaultMovePolicy());
        game.play();
        var snapshot = game.snapshot();
        for (Car car : CARS) {
            assertEquals(car.position(), snapshot.get(car.name()));
        }
    }

    @Test
    @DisplayName("우승자는 가장 멀리 간 자동차이다.")
    void should_return_correct_winners() {
        Game game = new Game(CARS, new FixNumberGenerator(CAN_MOVE), new DefaultMovePolicy());
        game.play();
        var winners = game.winners();
        for (Car car : CARS) {
            if (car.position() == 1) {
                assertTrue(winners.contains(car.name()));
            }
        }
    }

    @Test
    @DisplayName("우승자가 여러 명일 경우 모두 반환한다.")
    void should_return_all_winners_in_case_of_tie() {
        Game game = new Game(CARS, new FixNumberGenerator(CAN_MOVE), new DefaultMovePolicy());
        game.play();
        var winners = game.winners();
        assertEquals(CARS.size(), winners.size());
    }
}
