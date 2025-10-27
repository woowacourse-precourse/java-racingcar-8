package racingcar.domain;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.constants.ErrorMessage.CAR_NAME_INVALID_CHARACTERS;
import static racingcar.constants.ErrorMessage.CAR_NAME_TOO_LONG;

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
                .hasMessage(CAR_NAME_TOO_LONG.getMessage());
    }

    private static Stream<Arguments> longName() {
        return Stream.of(
                Arguments.of("javajigi"),
                Arguments.of("omgwow"),
                Arguments.of("abcdefghijk")
        );
    }

    @ParameterizedTest
    @MethodSource("notAlphabetName")
    @DisplayName("이름에 알파벳이 아닌 다른 문자면 오류가 발생한다")
    void 이름이_알파벳이_아니면_오류(String name) {
        //when, then
        assertThatThrownBy(() -> new Car(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(CAR_NAME_INVALID_CHARACTERS.getMessage());
    }

    private static Stream<Arguments> notAlphabetName() {
        return Stream.of(
                Arguments.of("abc12"),
                Arguments.of("@omg"),
                Arguments.of("하이")
        );
    }

    @Test
    @DisplayName("자동차는 무작위 값이 4 이상이면 전진한다")
    void 자동차는_전진_가능() {
        //given
        Car car = new Car("test");
        int pastPosition = car.getPosition();

        //when
        assertRandomNumberInRangeTest(
                () -> {
                    car.drive();
                    car.drive();
                    car.drive();
                },
                4, 5, 6
        );

        //then
        assertThat(car.getPosition()).isEqualTo(pastPosition + 3);
    }

    @Test
    @DisplayName("자동차는 무작위 값이 4 미만이면 전진하지 못한다")
    void 자동차_전진_불가() {
        //given
        Car car = new Car("test");
        int pastPosition = car.getPosition();

        //when
        assertRandomNumberInRangeTest(
                () -> {
                    car.drive();
                    car.drive();
                    car.drive();
                },
                1, 2, 3
        );

        //then
        assertThat(car.getPosition()).isEqualTo(pastPosition);
    }

    @Test
    @DisplayName("자동차의 toString은 이름과 현재 위치를 표현한다")
    void 자동차_toString_이름_위치_표현() {
        //given
        Car car = new Car("test");
        assertRandomNumberInRangeTest(
                () -> {
                    car.drive();
                    car.drive();
                    car.drive();
                },
                1, 2, 4
        );

        //when
        String carString = car.toString();

        //then
        assertThat(carString).isEqualTo("test : -");
    }
}
