package racingcar.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class NameParsingTest {

    private final RacingGameService service = new RacingGameServiceImpl();

    @Nested
    @DisplayName("정상 케이스")
    class ValidCases {

        @Test
        @DisplayName("쉼표 기준으로 split 하고, 공백을 trim 한다")
        void splitAndTrim() {
            List<String> names = service.parseNames("  pobi , woni,  jun ");
            assertThat(names).containsExactly("pobi", "woni", "jun");
        }

        @Test
        @DisplayName("단일 이름도 허용 (1~5자)")
        void singleName() {
            List<String> names = service.parseNames("pobi");
            assertThat(names).containsExactly("pobi");
        }
    }

    @Nested
    @DisplayName("비정상 케이스")
    class InvalidCases {

        @ParameterizedTest(name = "[{index}] 입력=\"{0}\" → 예외")
        @ValueSource(strings = {
                "",              // 빈 문자열
                "   ",           // 공백만
                "pobi, junhee",  // 6자 초과 존재 (junhee)
                ",pobi",         // 빈 토큰 존재
                "pobi,",         // 빈 토큰 존재
                "pobi,,jun",     // 빈 토큰 존재
        })
        @DisplayName("유효하지 않은 이름 목록이면 IllegalArgumentException")
        void invalidNames(String input) {
            assertThatThrownBy(() -> service.parseNames(input))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest(name = "[{index}] 입력=\"{0}\" → 예외")
        @ValueSource(strings = {
                "j",         // 1자는 OK라면 이 케이스는 통과 대상이지만, 요구에 맞춰 예외가 아니라면 수정 가능
                "123456",    // 6자
        })
        @DisplayName("이름 길이 제약: 1~5자만 허용 (여기선 6자 예외만 검증)")
        void lengthConstraint(String input) {
            if (input.length() >= 6) {
                assertThatThrownBy(() -> service.parseNames(input))
                        .isInstanceOf(IllegalArgumentException.class);
            }
        }
    }
}