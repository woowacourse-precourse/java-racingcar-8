package racingcar.util;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.exception.RacingcarException.BLANK_INPUT;

class CsvUtilTest {

    @Test
    void csv를_콤마_기준으로_분리해_리스트로_반환한다() {
        String input = " pobi,woni ";

        List<String> result = CsvUtil.convertCsvToList(input);

        assertThat(result).containsExactly("pobi", "woni");
    }

    @Test
    void 공백_또는_빈_csv는_예외를_발생시킨다() {
        String input = " ";

        assertThatThrownBy(() -> CsvUtil.convertCsvToList(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(BLANK_INPUT.getMessage());
    }

    @Test
    void 리스트를_csv_문자열로_변환한다() {
        List<String> input = List.of("pobi", "woni");

        assertThat(CsvUtil.convertListToCsv(input))
                .isEqualTo("pobi, woni");
        assertThat(CsvUtil.convertListToCsv(List.of())).isEmpty();
        assertThat(CsvUtil.convertListToCsv(null)).isEmpty();
    }
}
