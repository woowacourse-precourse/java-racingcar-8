package racingcar.car;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.errorMessage.CarErrorMessage.DUPLICATE_CAR_NAME;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.move.MoveForward;

class CarsTest {
    private Cars cars;

    @BeforeEach
    void setUp() {
        cars = new Cars(new MoveForward());
    }

    @DisplayName("자동차 이름을 쉼표로 구분해 여러 대 생성할 수 있다.")
    @Test
    void createCars_success() {
        cars.createCars("pobi,woni,jun");

        cars.racingOneChapter();
        List<CarScoreInfo> result = cars.toScoreInfos();

        assertThat(result).hasSize(3);
        assertThat(result.getFirst().name()).isEqualTo("pobi");
    }

    @DisplayName("자동차 이름이 중복되면 예외를 발생시킨다.")
    @Test
    void createCars_duplicateName_throwsException() {
        assertThatThrownBy(() -> cars.createCars("pobi,pobi"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(DUPLICATE_CAR_NAME); // DUPLICATE_CAR_NAME 메시지 일부
    }

}