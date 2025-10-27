package racingcar.util;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class StringUtilsTest {

    @Test
    @DisplayName("문자열 콤마기준 스플릿 테스트")
    void splitByCommaTest() {
        List<String> carNames = StringUtils.splitByComma("pobi,woni,jun");
        assertThat(carNames).containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("공백있을시 스플릿 테스트")
    void splitByCommaTest2() {
        List<String> carNames = StringUtils.splitByComma("pobi, woni ,jun");
        assertThat(carNames).containsExactly("pobi", "woni", "jun");
    }
}
