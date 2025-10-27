package racingcar.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CarNamesExtractorTest {
    @Test
    void 자동차_이름_분리_테스트1() {
        //given
        String input = "one, two, three";

        //when
        List<String> result = CarNamesExtractor.extractCarNames(input);

        //then
        assertThat(result).contains("one", "two", "three");
    }

    @Test
    void 자동차_이름_분리_테스트2() {
        //given
        String input = "one, t  wo, three";

        //when
        List<String> result = CarNamesExtractor.extractCarNames(input);

        //then
        assertThat(result).contains("one", "two", "three");
    }
}
