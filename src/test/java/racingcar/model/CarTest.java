package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.generator.RandomNumberGenerator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarTest {

    private static Car createCar(final String name) {
        return new Car(name);
    }

    private static Car createCar(RandomNumberGenerator randomNumberGenerator, final String name) {
        return new Car(randomNumberGenerator, name);
    }

    @DisplayName("생성자에 유효한 입력값(이름)을 입력하면 Car 인스턴스가 생성된다.")
    @Test
    void givenCarName_whenCreateCar_thenSuccess() {
        //Given
        final String name = "car";

        //When & Then
        assertThatCode(() -> createCar(name))
            .doesNotThrowAnyException();
    }

    @DisplayName("자동차 이름으로 null이 들어오면 예외가 발생한다.")
    @Test
    void thrownException_whenCarNameIsNull() {
        //Given
        final String name = null;

        //When & Then
        assertThatThrownBy(() -> createCar(name))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("자동차 이름에 공백은 안돼요.");
    }

    @DisplayName("자동차 이름이 5글자 초과이면 예외가 발생한다.")
    @Test
    void thrownException_whenCarNameLengthIsLimitOver() {
        //Given
        final String name = "자동차이름테스트";

        //When & Then
        assertThatThrownBy(() -> createCar(name))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("자동차 이름은 5글자 이하로만 가능해요.");
    }

    @DisplayName("자동차의 위치 값이 1 증가한다.")
    @Test
    void whenIncreasePosition_thenPositionIncreaseByOne() {
        //Given
        final Car car = createCar("car1");

        //When
        car.increasePosition();

        //Then
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @DisplayName("랜덤한 숫자의 값이 4 이상이면 자동차 위치의 값이 1 증가한다.")
    @Test
    void whenRandomNumberIsOver_thenPositionIncreaseByOne() {
        //Given
        final Car car = createCar((minRandomNumber,maxRandomNumber) -> 5, "car1");

        //When
        car.judgeMove();

        //Then
        assertThat(car.getPosition()).isEqualTo(1);
    }

    @DisplayName("랜덤한 숫자의 값이 4 미만이면 자동차 위치의 값이 변하지 않는다.")
    @Test
    void whenRandomNumberIsNotOver_thenPositionIsNotIncreaseByOne() {
        //Given
        final Car car = createCar((minRandomNumber,maxRandomNumber) -> 2, "car1");

        //When
        car.judgeMove();

        //Then
        assertThat(car.getPosition()).isEqualTo(0);
    }
}