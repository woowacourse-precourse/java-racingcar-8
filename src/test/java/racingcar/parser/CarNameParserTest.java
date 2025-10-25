package racingcar.parser;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CarNameParserTest {

    @Test
    public void 쉼표_구분자를_통해_자동차_이름을_파싱한다() {
        // given
        String carNames = "aaa,bbb,ccc";

        // when
        List<String> carNameList = CarNameParser.parse(carNames);

        // then
        assertThat(carNameList).containsExactly("aaa", "bbb", "ccc");
    }

    @Test
    public void 공백이_들어와도_구분자가_있으면_파싱한다() {
        // given
        String carNames = "a a,b  b,c c";

        // when
        List<String> carNameList = CarNameParser.parse(carNames);

        // then
        assertThat(carNameList).containsExactly("a a", "b  b", "c c");
    }

    @Test
    public void 구분자가_연달아_나오는_경우_공백으로_파싱한다() {
        // given
        String carNames = "aaa,,,bbb";

        // when
        List<String> carNameList = CarNameParser.parse(carNames);

        // then
        assertThat(carNameList).containsExactly("aaa", "", "", "bbb");
    }

    @Test
    public void 맨_뒤에_문자열도_공백으로_파싱한다() {
        // given
        String carNames = "aaa,bbb,ccc,";

        // when
        List<String> carNameList = CarNameParser.parse(carNames);

        // then
        assertThat(carNameList).containsExactly("aaa", "bbb", "ccc", "");
    }

    @Test
    public void 구분자가_아니면_일반_문자로_간주한다() {
        // given
        String carNames = "!@#,$%^,&*(";

        // when
        List<String> carNameList = CarNameParser.parse(carNames);

        // then
        assertThat(carNameList).containsExactly("!@#", "$%^", "&*(");
    }
}