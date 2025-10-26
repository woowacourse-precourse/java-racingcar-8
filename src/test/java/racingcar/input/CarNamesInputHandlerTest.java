package racingcar.input;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CarNamesInputHandlerTest {

    @Test
    @DisplayName("자동차 이름 분리 로직을 검증한다")
    void splitCarNames() {
        // given
        CarNamesInputHandler carNamesInputHandler = new CarNamesInputHandler();
        String input = "pobi,woni,jun";

        // when
        List<String> result = carNamesInputHandler.splitCarNames(input);

        // then
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("단일 자동차 이름을 분리할 수 있다")
    void splitSingleCarName() {
        // given
        CarNamesInputHandler carNamesInputHandler = new CarNamesInputHandler();
        String input = "pobi";

        // when
        List<String> result = carNamesInputHandler.splitCarNames(input);

        // then
        assertThat(result).containsExactly("pobi");
    }

    @Test
    @DisplayName("공백이 포함된 자동차 이름을 올바르게 처리한다")
    void splitCarNamesWithSpaces() {
        // given
        CarNamesInputHandler carNamesInputHandler = new CarNamesInputHandler();
        String input = " pobi , woni , jun ";

        // when
        List<String> result = carNamesInputHandler.splitCarNames(input);

        // then
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }
}