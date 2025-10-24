package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;

public class CarsTest {

    @Test
    void 문자열을_쉼표_기준으로_분리() {
        String userInput = "pobi,woni,jun";

        Cars cars = Cars.from(userInput);
        List<Car> carList = cars.getCars();

        assertThat(carList).hasSize(3);
        assertThat(carList).extracting(Car::getName)
                .containsExactly("pobi", "woni", "jun");
    }

    @Test
    void 이름_갯수_2미만_예외처리() {
        String userInput = "pobi";

        assertThatThrownBy(() -> {
            Cars.from(userInput);
        }).hasMessage("자동차 이름을 2대 이상 입력해주세요.");
    }

    @Test
    void 공백으로_구성된_이름이_있으면_예외처리() {
        String userInput = "pobi, ,woni";

        assertThatThrownBy(() -> {
            Cars.from(userInput);
        }).hasMessage("자동차 이름은 공백으로 이루어질 수 없습니다.");
    }

    @Test
    void 자동차이름_중복_존재_시_예외처리() {
        String userInput = "pobi,pobi";

        assertThatThrownBy(() -> {
            Cars.from(userInput);
        }).hasMessage("자동차 이름이 중복되지 않게 해주세요.");
    }

}
