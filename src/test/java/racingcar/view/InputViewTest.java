package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputViewTest {
    private final InputView inputView = new InputView();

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

    @Test
    @DisplayName("시도 횟수가 0 이하일 때 예외 발생")
    void invalidTryCountThrowsException() {
        // when & then
        assertThatThrownBy(() -> invokeParsePositiveInteger("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상의 정수");

        assertThatThrownBy(() -> invokeParsePositiveInteger("-3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1 이상의 정수");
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

    private void invokeParsePositiveInteger(String input) {
        try {
            var method = InputView.class.getDeclaredMethod("parsePositiveInteger", String.class);
            method.setAccessible(true);
            method.invoke(inputView, input);
        } catch (Exception e) {
            if (e.getCause() instanceof IllegalArgumentException cause) {
                throw cause;
            }
            throw new RuntimeException(e);
        }
    }
}