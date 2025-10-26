package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OutputViewTest {

    @Test
    @DisplayName("출력할 데이터가 비어 있으면 예외 발생")
    void emptyResultList_shouldThrowException() {
        assertThatThrownBy(() -> OutputView.printRoundResult(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("출력할 데이터가 없습니다.");
    }

    @Test
    @DisplayName("출력할 데이터가 null이면 예외 발생")
    void nullResultList_shouldThrowException() {
        assertThatThrownBy(() -> OutputView.printRoundResult(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("출력할 데이터가 없습니다.");
    }
}
