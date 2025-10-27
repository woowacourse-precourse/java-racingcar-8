package racingcar.adapter.input;

import static org.assertj.core.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.CarName;

class InputParserNamesTrimTest {
    @Test
    void 이름_리스트_콤마_기준_trim() {
        List<CarName> names = InputParser.parseNames("pobi, woni , jun");
        assertThat(names).extracting(CarName::value)
                .containsExactly("pobi", "woni", "jun");
    }
}