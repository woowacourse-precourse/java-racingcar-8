package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class MoveNumberTest {
    @ParameterizedTest
    @ValueSource(strings = {"2", "4", "16", "230"})
    void 객체_생성(String testNumber) {
        MoveNumber moveNumber = MoveNumberFactory.createMoveNumber(testNumber);

        assertThat(moveNumber.moveNumber()).isEqualTo(Integer.parseInt(testNumber));
    }
}