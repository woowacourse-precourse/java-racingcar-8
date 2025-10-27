package racingcar.domain;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

class NameParserTest {

    @Test
    void 입력문자열을_쉼표로_정상적으로_분리한다() {
        List<String> names = NameParser.parseNames("pobi,woni,jun");
        assertThat(names).containsExactly("pobi", "woni", "jun");
    }

//    @Test
//    void 공백이_포함되어도_정상적으로_분리된다() {
//        List<String> names = NameParser.parseNames("pobi , woni , jun ");
//        assertThat(names).containsExactly("pobi", "woni", "jun");
//    }

    @Test
    void 빈_문자열이면_예외가_발생한다() {
        assertThatThrownBy(() -> NameParser.parseNames(""))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
