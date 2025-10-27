package racingcar.adapter.input;

import static org.assertj.core.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.domain.CarName;

class InputParserSingleNameTest {
    @Test
    void 단일_이름_허용() {
        List<CarName> names = InputParser.parseNames("pobi");
        assertThat(names).extracting(CarName::value).containsExactly("pobi");
    }
}