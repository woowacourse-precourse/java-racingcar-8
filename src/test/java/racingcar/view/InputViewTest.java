package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputViewTest {

    @Test
    @DisplayName("중복된 자동차 이름 입력 시 예외 발생")
    void duplicateCarNamesThrowsException() {
        //given
        InputView inputView = new InputView();
        List<String> duplicatedNames = List.of("pobi", "woni", "pobi");

        //when & then
        assertThatThrownBy(() -> invokeValidateDuplicateNames(inputView, duplicatedNames))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }

    private void invokeValidateDuplicateNames(InputView inputView, List<String> names) {
        try {
            var method = InputView.class.getDeclaredMethod("validateDuplicateNames", List.class);
            method.setAccessible(true);
            method.invoke(inputView, names);
        } catch (Exception e) {
            if (e.getCause() instanceof IllegalArgumentException cause) {
                throw cause;
            }
            throw new RuntimeException(e);
        }
    }
}