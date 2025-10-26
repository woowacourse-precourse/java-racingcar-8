package racingcar.parser;

import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class InputParserTest {

    @Test
    void 자동차_이름이_쉼표로_구분되어_입력되면_각이름을구분하여리스트로_변환해야_한다() {
        String inputString = "러셀,르끌레르,베르스타펜";
        List<String> carNames = InputParser.parseCarNamesToList(inputString);
        SoftAssertions.assertSoftly(softly -> {
            assertThat(carNames).hasSize(3);
            assertThat(carNames).isEqualTo(List.of("러셀", "르끌레르", "베르스타펜"));
        });
    }

    @Test
    void 자동차_이름에_공백이_포함되면_예외가_발생해야_한다() {
        String inputString = ",러셀,르끌레르";
        assertThatThrownBy(() -> InputParser.parseCarNamesToList(inputString))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_이름의_구분자가_쉼표가_아니면_예외가_발생해야_한다() {
        String inputString = "러셀.르끌레르,베르스타펜";
        assertThatThrownBy(() -> InputParser.parseCarNamesToList(inputString))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도_횟수에_숫자_문자열이_입력되면_정수로_변환된다() {
        String inputString = "10";
        int tryNumber = InputParser.parseRoundNumberToInteger(inputString);
        assertThat(tryNumber).isEqualTo(10);
    }

    @Test
    void 시도_횟수에_문자가_입력되면_예외가_발생해야_한다() {
        String inputString = "10회";
        assertThatThrownBy(() -> InputParser.parseRoundNumberToInteger(inputString))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도_횟수에_소수_문자열이_입력되면_예외가_발생해야_한다() {
        String inputString = "12.0";
        assertThatThrownBy(() -> InputParser.parseRoundNumberToInteger(inputString))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
