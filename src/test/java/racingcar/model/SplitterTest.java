package racingcar.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class SplitterTest {
    @Test
    void 이름이_잘_나누어_지는_지() {
        // given
        Splitter splitter = new Splitter();
        String input = "a,b,c";

        // when
        List<String> carNames = splitter.carNames(input);

        // then
        assertThat(carNames).containsExactly("a", "b", "c");
    }

    @Test
    void 공백이_있어도_이름이_잘_나누어_지는_지() {
        // given
        Splitter splitter = new Splitter();
        String input = "a,b , c  ";

        // when
        List<String> result = splitter.carNames(input);

        // then
        assertThat(result).containsExactly("a", "b", "c");
    }
}
