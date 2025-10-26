package racingcar;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.utils.CarFactory;
import racingcar.utils.InputPreProcessor;

public class InputTest {

    @Test
    void 입력받은_자동차_이름을_파싱한다() {
        String input = "pobi,woni, crong";

        String[] names = InputPreProcessor.processCarNames(input);
        assertThat(names).containsExactly("pobi", "woni", "crong");
    }

    @Test
    void 이름이_5자_초과일_경우_예외처리() {
        String input = "pobiiii,woni,crong";

        assertThatThrownBy(() -> InputPreProcessor.processCarNames(input)).isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("자동차 이름은 5자를 초과할 수 없습니다.");
    }

    @Test
    void 이름이_공백일_경우_예외처리() {
        String input = "";

        assertThatThrownBy(() -> InputPreProcessor.processCarNames(input)).isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("자동차 이름은 공백일 수 없습니다.");
    }

    @Test
    void 자동차_이름_목록을_바탕으로_자동차_객체를_생성한다() {
        String[] carNames = {"pobi", "woni", "crong"};
        Car[] cars = CarFactory.makeCars(carNames);
        assertThat(cars.length).isEqualTo(3);
    }

    @Test
    void 횟수를_전처리한다() {
        String input = " 5 ";
        int tryCount = InputPreProcessor.processTryCount(input);
        assertThat(tryCount).isEqualTo(5);
    }

    @Test
    void 횟수가_숫자가_아닐_경우_예외처리() {
        String input = "1 2";

        assertThatThrownBy(() -> InputPreProcessor.processTryCount(input)).isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("시도 횟수가 적절하지 않습니다.");
    }

    @Test
    void 횟수가_양수가_아닐_경우_예외처리() {
        String input = "-3";

        assertThatThrownBy(() -> InputPreProcessor.processTryCount(input)).isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("시도 횟수는 양수여야 합니다.");
    }

    @Test
    void 횟수가_int_최대값을_초과할_경우_예외처리() {
        String input = "2147483648";

        assertThatThrownBy(() -> InputPreProcessor.processTryCount(input)).isInstanceOf(IllegalArgumentException.class)
          .hasMessageContaining("시도 횟수가 적절하지 않습니다.");
    }

}
