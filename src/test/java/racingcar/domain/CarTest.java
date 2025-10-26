package racingcar.domain;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CarTest {

    @ParameterizedTest
    @MethodSource("longName")
    @DisplayName("이름이 5글자 초과면 오류가 발생한다")
    void 이름이_5글자_이상이면_오류_발생(String name) {
        //when, then
        assertThatThrownBy(() -> new Car(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하만 가능합니다.");
    }

    private static Stream<Arguments> longName() {
        return Stream.of(
                Arguments.of("javajigi"),
                Arguments.of("omgwow"),
                Arguments.of("abcdefghijk")
        );
    }

    @Test
    @DisplayName("자동차는 한 칸씩 전진할 수 있다")
    void 자동차는_전진_가능() {
        //given
        Car car = new Car("test");
        int pastPosition = car.getPosition();

        //when
        car.drive();
        car.drive();

        //then
        assertThat(car.getPosition()).isEqualTo(pastPosition + 2);
    }
    
    @Test
    @DisplayName("자동차의 toString은 이름과 현재 위치를 표현한다")
    void 자동차_toString_이름_위치_표현() {
        //given
        Car car = new Car("test");
        car.drive();
        car.drive();

        //when
        String carString = car.toString();

        //then
        assertThat(carString).isEqualTo("test : ---");
    }
}
