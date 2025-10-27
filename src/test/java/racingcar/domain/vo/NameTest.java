package racingcar.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("단일 이름 값의 규칙을 검증한다.")
class NameTest {

    @Nested
    @DisplayName("정상 동작 테스트")
    class HappyPathTests {

        @Test
        @DisplayName("영문 대소문자만으로 이루어진 이름은 허용한다.")
        void 대소문자_영문() {
            // given & when
            Name name = new Name("aBc");

            // then
            assertThat(name.getValue()).isEqualTo("aBc");
        }

        @Test
        @DisplayName("공백 포함 이름도 허용된다.(길이 5자 이하)")
        void 공백_포함() {
            // given & when
            Name name = new Name("a b c");

            // then
            assertThat(name.getValue()).isEqualTo("a b c");
        }
    }

    @Nested
    @DisplayName("예외 및 엣지 케이스 테스트")
    class EdgeCaseTests {

        @Test
        @DisplayName("이름의 양쪽에 공백이 존재할 경우 허용되며 양쪽의 공백은 제거된다.")
        void 양쪽_공백_포함() {
            // given & when
            Name name = new Name(" abc ");

            // then
            assertThat(name.getValue()).isEqualTo("abc");
        }

        @Test
        @DisplayName("이름의 길이가 5자를 초과하면 예외가 발생한다.")
        void 길이_초과() {
            assertThatThrownBy(() -> new Name("abcdef"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("이름은 5자 이하여야 합니다.");
        }

        @Test
        @DisplayName("허용되지 않은 문자가 포함되면 예외가 발생한다.")
        void 허용되지_않은_문자_숫자() {
            assertThatThrownBy(() -> new Name("ab1"))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("허용되지 않은 문자가 포함되면 예외가 발생한다.")
        void 허용되지_않은_문자_한글() {
            assertThatThrownBy(() -> new Name("한글"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("이름은 영문과 공백만 사용할 수 있습니다.");
        }

        @Test
        @DisplayName("빈 문자열은 예외가 발생한다.")
        void 빈_문자열() {
            assertThatThrownBy(() -> new Name(""))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("입력이 비었습니다.");
        }

        @Test
        @DisplayName("공백만 있는 문자열은 예외가 발생한다.")
        void 공백만문자열() {
            assertThatThrownBy(() -> new Name("  "))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("입력이 비었습니다.");
        }
    }
}