package racingcar.view;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static racingcar.enums.ErrorMessage.*;

class InputViewTest {

    private final InputView inputView = new InputView();

    @Test
    @DisplayName("[SUCCESS] 입력한 이름에 대하여 쉼표를 기준으로 구분하여 반환한다.")
    public void name_split_from_comma() {
        // given
        String names = "pobi,woni,jun";

        // when
        List<String> results = inputView.validateNames(names);

        // then
        Assertions.assertThat(results).isEqualTo(List.of("pobi", "woni", "jun"));
    }

    @Test
    @DisplayName("[ERROR] 이름이 5자를 초과하면 오류가 발생한다.")
    public void name_not_over_five_characters() {
        // given
        String names = "pobipobi,woni,jun";

        // when & then
        Assertions.assertThatThrownBy(() -> inputView.validateNames(names))
                .hasMessageContaining(NAME_OVER_FIVE.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }


    @Test
    @DisplayName("[ERORR] 이름이 공백 또는 null이면 오류가 발생한다.")
    public void name_not_blank() {
        // given
        String names = "pobi,,jun";

        // when & then
        Assertions.assertThatThrownBy(() -> inputView.validateNames(names))
                .hasMessageContaining(NAME_IS_BLANK.getMessage())
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("[SUCCESS] 자동차가 이동할 횟수가 정수인 경우, 정수로 변환 후 반환한다.")
    public void move_num_is_integer() {
        // given
        String num = "45";

        // when
        Integer numberOfMoves = inputView.validateMoveNum(num);

        // then
        Assertions.assertThat(numberOfMoves).isEqualTo(45);
    }


    @Test
    @DisplayName("[ERROR] 자동차가 이동할 횟수가 음수인 경우, 예외가 발생한다.")
    public void move_num_is_nagetive() {
        // given
        String num = "-7";

        // when & then
        Assertions.assertThatThrownBy(() -> inputView.validateMoveNum(num))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(NUM_NOT_POSITIVE.getMessage());
    }

    @Test
    @DisplayName("[ERROR] 자동차가 이동할 횟수가 정수가 아닌 실수인 경우, 예외가 발생한다.")
    public void move_num_is_float() {
        // given
        String num = "128.23";

        // when & then
        Assertions.assertThatThrownBy(() -> inputView.validateMoveNum(num))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(NUM_CONTAINS_CHAR.getMessage());
    }


    @Test
    @DisplayName("[ERROR] 자동차가 이동할 횟수가 숫자가 아닌 문자인 경우, 예외가 발생한다.")
    public void move_num_is_character() {
        // given
        String num = "%hello&";

        // when & then
        Assertions.assertThatThrownBy(() -> inputView.validateMoveNum(num))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(NUM_CONTAINS_CHAR.getMessage());
    }
}