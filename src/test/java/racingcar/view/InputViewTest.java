package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class InputViewTest {

    @ParameterizedTest
    @ValueSource(strings = {"pobi,woni,jun", "pobi , woni , jun"})
    @DisplayName("이름 문자열이 주어지면 공백을 제거하고 정제된 리스트를 반환해야 한다.")
    void whenInputContainsSpaces_thenTrimmedNamesReturned(String input) {
        // when
        List<String> result = InputView.parseNames(input);

        // then
        assertThat(result).containsExactly("pobi", "woni", "jun");
    }

}
