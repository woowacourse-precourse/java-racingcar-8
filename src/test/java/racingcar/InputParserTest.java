package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.controller.InputParser;
import racingcar.model.Car;

public class InputParserTest {

    @Test
    void 자동차_이름을_쉼표로_분리한다() {
        String carNamesInput = "pobi,woni,jun";

        List<String> carList = InputParser.parseCarNames(carNamesInput);

        assertThat(carList).hasSize(3);
        assertThat(carList).containsExactly("pobi", "woni", "jun");
    }
}
