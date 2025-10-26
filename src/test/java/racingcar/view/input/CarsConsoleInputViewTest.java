package racingcar.view.input;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.view.exception.EmptyCarNameInputException;
import racingcar.view.exception.InvalidCarInputFormatException;

import java.lang.reflect.Method;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

class CarsConsoleInputViewTest {

    private final CarsConsoleInputView inputView = new CarsConsoleInputView();

    @Test
    @DisplayName("쉼표로 구분된 유효한 자동차 이름 입력 시 Car 리스트가 정상적으로 생성된다")
    void generateCarList_success() throws Exception {
        Method parseCars = CarsConsoleInputView.class.getDeclaredMethod("parseCars", String.class);
        parseCars.setAccessible(true);

        List<Car> cars = (List<Car>) parseCars.invoke(inputView, "pobi,woni,jun");

        assertThat(cars).hasSize(3);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName()).isEqualTo("woni");
        assertThat(cars.get(2).getName()).isEqualTo("jun");
    }

    @Test
    @DisplayName("자동차 이름에 공백 문자열이 포함되어 있으면 EmptyCarNameInputException이 발생한다")
    void validateEmptyName_throwsException() throws Exception {
        Method validateEmptyName = CarsConsoleInputView.class.getDeclaredMethod("validateEmptyName", String.class);
        validateEmptyName.setAccessible(true);

        assertThatThrownBy(() -> validateEmptyName.invoke(inputView, "pobi,,woni"))
                .getCause()
                .isInstanceOf(EmptyCarNameInputException.class);
    }

    @Test
    @DisplayName("입력된 쉼표 개수가 이름 개수와 맞지 않으면 InvalidCarInputFormatException이 발생한다")
    void validateInputNameCount_throwsException() throws Exception {
        Method validateInputNameCount = CarsConsoleInputView.class.getDeclaredMethod("validateInputNameCount", String.class);
        validateInputNameCount.setAccessible(true);

        assertThatThrownBy(() -> validateInputNameCount.invoke(inputView, "pobi,woni,"))
                .getCause()
                .isInstanceOf(InvalidCarInputFormatException.class);
    }
}