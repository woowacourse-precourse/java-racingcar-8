package racingcar;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static racingcar.InputView.carNameParser;
import static racingcar.InputView.numberParser;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputViewTest {

    @Test
    @DisplayName("이름 정상 입력")
    void inputNameNormal() {
        // given
        String name = "abcd,abc,def";

        // when
        List<Car> cars = carNameParser(name);

        //then
        Assertions.assertThat(cars)
                .hasSize(3)
                .extracting(Car::getName)
                .containsExactly("abcd", "abc", "def");
    }

    @Test
    @DisplayName("이름 5자 초과 입력")
    void nameExceedingCharacters() {
        // given
        String name = "abcdde,abc,def";

        // when & then
        assertThatThrownBy(() -> carNameParser(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 5자 이하여야 합니다.");

    }

    @Test
    @DisplayName("공백 입력")
    void nameIsBlank() {
        // given
        String name = ",abcd";

        // when & then
        assertThatThrownBy(() -> carNameParser(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("잘못된 입력입니다.");
    }


    @Test
    @DisplayName("숫자 정상 입력")
    void gameNumberTest() {
        // given
        String stringNum = "6";

        // when
        int number = numberParser(stringNum);

        // then
        Assertions.assertThat(number).isEqualTo(6);
    }

    @Test
    @DisplayName("문자열 입력시 에러")
    void numberError() {
        // given
        String stringNum = "A";

        // when & then
        assertThatThrownBy(() -> numberParser(stringNum))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자만 입력 가능합니다.");
    }
}