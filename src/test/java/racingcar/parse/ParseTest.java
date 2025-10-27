package racingcar.parse;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class ParseTest {

    @Nested
    class SplitByDelimiterTest {

        @Test
        @DisplayName("쉼표(,) 기준으로 자동차 이름을 분리한다")
        void splitByDelimiter_basic() {
            List<String> carNamesInput = Parse.splitByDelimiter("pobi,woni,jun");
            assertThat(carNamesInput).containsExactly("pobi", "woni", "jun");
        }

        @Test
        @DisplayName("쉼표 없이 단일 이름인 경우 리스트 한 개로 반환한다")
        void splitByDelimiter_single() {
            List<String> carNamesInput = Parse.splitByDelimiter("pobi");
            assertThat(carNamesInput).containsExactly("pobi");
        }

        @Test
        @DisplayName("구분자만 존재하면 리스트가 생성되지 않는다")
        void splitByDelimiter_delimiterOnly() {
            List<String> carNamesInput = Parse.splitByDelimiter(",,,");
            assertThat(carNamesInput).containsExactly();
        }

    }

    // 정수 변환 예외는 TryCountValidatorTest에서 테스트 완료
    @Nested
    class ParseIntTest {

        @ParameterizedTest
        @ValueSource(strings = {"1", "12", "123"})
        @DisplayName("숫자 문자열은 정수로 변환한다")
        void parseInt_valid(String input) {
            int value = Parse.parseInt(input);
            assertThat(value).isEqualTo(Integer.parseInt(input));
        }
    }
}
