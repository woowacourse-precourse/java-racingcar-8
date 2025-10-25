package racingcar.parser;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CarNameParserTest {

    @Test
    void Should_ParseCorrectly_When_InputContainsComma() {
        // given
        String carNames = "aaa,bbb,ccc";

        // when
        List<String> carNameList = CarNameParser.parse(carNames);

        // then
        assertThat(carNameList).containsExactly("aaa", "bbb", "ccc");
    }

    @Test
    void Should_ParseCorrectly_When_InputContainsCommaAndBlank() {
        // given
        String carNames = "a a,b  b,c c";

        // when
        List<String> carNameList = CarNameParser.parse(carNames);

        // then
        assertThat(carNameList).containsExactly("a a", "b  b", "c c");
    }

    @Test
    void Should_ParseBlanks_When_DelimitersAreConsecutive() {
        // given
        String carNames = "aaa,,,bbb";

        // when
        List<String> carNameList = CarNameParser.parse(carNames);

        // then
        assertThat(carNameList).containsExactly("aaa", "", "", "bbb");
    }

    @Test
    void Should_ParseBlanks_When_DelimitersAreAtTheEnd() {
        // given
        String carNames = "aaa,bbb,ccc,";

        // when
        List<String> carNameList = CarNameParser.parse(carNames);

        // then
        assertThat(carNameList).containsExactly("aaa", "bbb", "ccc", "");
    }

    @Test
    void Should_TreatAsLiteral_When_NotDelimiter() {
        // given
        String carNames = "!@#,$%^,&*(";

        // when
        List<String> carNameList = CarNameParser.parse(carNames);

        // then
        assertThat(carNameList).containsExactly("!@#", "$%^", "&*(");
    }
}