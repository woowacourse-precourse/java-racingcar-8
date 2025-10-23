package racingcar.service;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.dto.Cars;
import racingcar.model.Car;

class RacingGameTest {
    private Cars cars;

    private final int ATTEMPT = 3;

    @BeforeEach
    void init() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");

        cars = new Cars(List.of(car1, car2));
    }

    @Test
    @DisplayName("이동 가능한 경우 Position 1 증가.")
    void increasePositionWhenCanMove() throws Exception{
        // given
        MoveStrategy moveStrategy = new AlwaysTrueMoveStrategy();
        RacingGame racingGame = new RacingGame(moveStrategy);

        // when
        racingGame.executeRound(cars);

        // then
        Car pobi = this.cars.getCars().get(0);
        Car woni = this.cars.getCars().get(1);
        assertThat(pobi.getPosition()).isEqualTo(1);
        assertThat(woni.getPosition()).isEqualTo(1);
    }

    @Test
    @DisplayName("이동 가능한 경우 Position 그대로.")
    void remainPositionWhenCanNotMove() throws Exception{
        // given
        MoveStrategy moveStrategy = new AlwaysFalseMoveStrategy();
        RacingGame racingGame = new RacingGame(moveStrategy);

        // when
        racingGame.executeRound(cars);

        // then
        Car pobi = this.cars.getCars().get(0);
        Car woni = this.cars.getCars().get(1);
        assertThat(pobi.getPosition()).isEqualTo(0);
        assertThat(woni.getPosition()).isEqualTo(0);
    }

    @Test
    @DisplayName("여러 라운드 실행시 누적 확인")
    void increasePositionWhenSeveralRound() throws Exception{
        // given
        MoveStrategy moveStrategy = new AlwaysTrueMoveStrategy();
        RacingGame racingGame = new RacingGame(moveStrategy);

        // when
        for (int i = 0; i < ATTEMPT; i++) {
            racingGame.executeRound(cars);
        }

        // then
        Car pobi = this.cars.getCars().get(0);
        Car woni = this.cars.getCars().get(1);
        assertThat(pobi.getPosition()).isEqualTo(ATTEMPT);
        assertThat(woni.getPosition()).isEqualTo(ATTEMPT);
    }
}