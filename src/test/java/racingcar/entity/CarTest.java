package racingcar.entity;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static racingcar.entity.Car.EXCEPTION_MESSAGE_MAXIMUM_NAME;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;

class CarTest {
    private static final Car CAR1 = new Car("test1", Position.ZERO);
    private static final Car CAR2 = new Car("test2", new Position(1));

    @Test
    void 자동차_위치_비교() {
        //given
        List<Car> value = new ArrayList<>(List.of(CAR1, CAR2));

        //when
        value.sort(Collections.reverseOrder());

        //then
        assertThat(value.getFirst()).isEqualTo(CAR2);
    }

    @Test
    void 자동차_이름을_콤마로_연결() {
        //given
        List<Car> value = new ArrayList<>(List.of(CAR1, CAR2));

        //when
        String result = value.stream()
                .map(Car::name)
                .collect(Collectors.joining(","));

        //then
        assertThat(result).isEqualTo("test1,test2");
    }

    @Test
    void 이름_길이_예외_테스트() {
        //then
        assertThatThrownBy(() -> new Car("123456", Position.ZERO))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(EXCEPTION_MESSAGE_MAXIMUM_NAME);
    }

}