package racingcar.model.input;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.model.delimiter.Delimiter;
import racingcar.model.delimiter.DelimiterProvider;

class InputSplitterImplTest {
    private final DelimiterProvider delimiterProvider = new MockDelimiterProvider();
    private final InputSplitter inputSplitter = new InputSplitterImpl(delimiterProvider);

    @Test
    void 구분자로_이어진_입력을_분리한다() {
        // given
        Delimiter delimiter = delimiterProvider.carNameDelimiter();
        List<String> originalInput = List.of("a", "b", "c", "d", "e");

        String joinedInput = String.join(delimiter.getValue(), originalInput);

        // when
        List<String> splitInput = inputSplitter.splitCarNames(joinedInput);

        // then
        assertThat(splitInput).containsExactlyElementsOf(originalInput);
    }

    private static class MockDelimiterProvider implements DelimiterProvider {
        @Override
        public Delimiter carNameDelimiter() {
            return Delimiter.COMMA;
        }

        @Override
        public Delimiter winnerNameDelimiter() {
            return Delimiter.COMMA_SPACE;
        }
    }
}
