package racingcar;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CarTest {

    @DisplayName("자동차 객체 생성 성공")
    @ParameterizedTest
    @ValueSource(strings = {"pobi", "woni", "jun"})
    void of(String carName) {
        //when
        Car car = Car.of(carName, new RandomMoveStrategy());

        //then
        assertNotNull(car);
    }

    @DisplayName("자동차 이동 성공")
    @ParameterizedTest
    @ValueSource(ints = {1, 10, Integer.MAX_VALUE})
    void tryMoveForward_success(int moveCount) {
        //given
        Car car = Car.of(
                "pobi"
                , new MoveStrategy() {
                    @Override
                    public boolean canMove() {
                        return true;
                    }
                });

        //when
        for (int i = 0; i < moveCount; i++) {
            car.tryMoveForward();
        }

        assertEquals(moveCount, car.getPosition());
    }

    @DisplayName("자동차 이동 실패")
    @ParameterizedTest
    @ValueSource(ints = {1, 10, Integer.MAX_VALUE})
    void tryMoveForward_but_failed(int moveCount) {
        //given
        Car car = Car.of(
                "pobi"
                , new MoveStrategy() {
                    @Override
                    public boolean canMove() {
                        return false;
                    }
                });

        //when
        for (int i = 0; i < moveCount; i++) {
            car.tryMoveForward();
        }

        assertEquals(0, car.getPosition());
    }
}