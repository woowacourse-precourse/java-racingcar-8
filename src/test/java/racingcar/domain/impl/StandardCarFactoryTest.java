package racingcar.domain.impl;

import racingcar.domain.Car;
import racingcar.domain.CarFactory;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StandardCarFactoryTest {

    private CarFactory carFactory;

    @BeforeEach
    void setUp() {
        carFactory = new StandardCarFactory(5);
    }

    @Test
    @DisplayName("자동차 이름이 5자를 초과하면 예외를 발생시킨다.")
    void createCars_With_Name_Exceeding_5_Chars_Should_Throw_Exception() {
        // given
        String longNameInput = "pobi,longname,woni";

        // when & then
        assertThatThrownBy(() -> carFactory.createCarsFromNames(longNameInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("유효한 자동차 이름들을 입력받아 Car 객체 리스트를 생성한다.")
    void createCars_With_Valid_Names_Should_Return_Car_List() {
        // given
        String validNamesInput = "pobi,woni";

        // when
        List<Car> cars = carFactory.createCarsFromNames(validNamesInput);

        // then
        assertThat(cars).isNotNull();
        assertThat(cars.size()).isEqualTo(2);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName()).isEqualTo("woni");
    }

    @ParameterizedTest
    @ValueSource(strings = {"pobi,,woni", "pobi, ,woni"})
    @DisplayName("자동차 이름에 공백 또는 빈 이름이 포함되면 예외를 발생시킨다.")
    void createCars_With_Blank_Or_Empty_Name_Should_Throw_Exception(String invalidInput) {
        // when & then
        assertThatThrownBy(() -> carFactory.createCarsFromNames(invalidInput))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
