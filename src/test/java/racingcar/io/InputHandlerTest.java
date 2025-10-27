package racingcar.io;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import racingcar.domain.vo.AttemptCount;
import racingcar.domain.vo.Name;

class InputHandlerTest {

    private InputStream originalIn;

    @BeforeEach
    void setUp() {
        originalIn = System.in;
    }

    @AfterEach
    void tearDown() {
        Console.close();
        System.setIn(originalIn);
    }

    private void feed(String line) {
        String payload = line + System.lineSeparator();
        System.setIn(new ByteArrayInputStream(payload.getBytes(StandardCharsets.UTF_8)));
    }

    @Nested
    @DisplayName("parseNames()")
    class ParseNames {

        @Test
        @DisplayName("\"abc,def,gh\" -> [abc, def, gh]")
        void 정상_이름_리스트_파싱() {
            // given
            feed("abc,def,gh");
            InputHandler inputHandler = new InputHandler();

            // when
            List<Name> names = inputHandler.parseNames();

            // then
            assertThat(names).extracting(Name::getValue)
                    .containsExactly("abc", "def", "gh");
        }

        @Test
        @DisplayName("빈 입력 -> 예외 발생")
        void 빈_입력_예외_발생() {
            // given
            feed("   ");

            // when
            InputHandler inputHandler = new InputHandler();

            // then
            assertThatThrownBy(inputHandler::parseNames)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("입력이 비었습니다.");
        }

        @Test
        @DisplayName("빈 토큰 포함(\"a,,b\") -> 예외 발생")
        void 빈_토큰_포함_예외_발생() {
            // given
            feed("a,,b");
            InputHandler inputHandler = new InputHandler();

            // when & then
            assertThatThrownBy(inputHandler::parseNames)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("입력이 비었습니다.");
        }

        @Test
        @DisplayName("규칙 위반 토큰 포함(\"a1,b\") -> 예외 발생")
        void 규칙_위반_토큰_포함_예외_발생() {
            // given
            feed("a1,b");
            InputHandler inputHandler = new InputHandler();

            // when & then
            assertThatThrownBy(inputHandler::parseNames)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("이름은 영문과 공백만 사용할 수 있습니다.");
        }

        @Test
        @DisplayName("이름 길이 5 초과(\"abcdef\") -> 예외 발생")
        void 길이_초과_토큰_포함_예외_발생() {
            // given
            feed("abcdef");
            InputHandler inputHandler = new InputHandler();

            // when & then
            assertThatThrownBy(inputHandler::parseNames)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("이름은 5자 이하여야 합니다.");
        }
    }

    @Nested
    @DisplayName("readAttemptCount()")
    class ReadAttemptCount {

        @Test
        @DisplayName("\"3\" -> AttemptCount(3)")
        void 숫자_정수_문자열() {
            // given
            feed("3");
            InputHandler inputHandler = new InputHandler();

            // when
            AttemptCount count = inputHandler.readAttemptCount();

            // then
            assertThat(count.getValue()).isEqualTo(3);
        }

        @Test
        @DisplayName("공백만 입력 -> 예외 발생(validInput에서)")
        void 공백_예외_발생() {
            // given
            feed("   ");
            InputHandler inputHandler = new InputHandler();

            // when & then
            assertThatThrownBy(inputHandler::readAttemptCount)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("입력이 비었습니다.");
        }

        @Test
        @DisplayName("숫자 아님(\"abc\") -> 예외 발생(정규식 \\d+)")
        void 숫자X_예외_발생() {
            // given
            feed("abc");
            InputHandler inputHandler = new InputHandler();

            // when & then
            assertThatThrownBy(inputHandler::readAttemptCount)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("경주 횟수는 양의 정수여야 합니다.");
        }

        @Test
        @DisplayName("음수(\"-3\") -> 예외 발생(정규식 \\d+ 불일치)")
        void 음수_문자열_예외_발생() {
            // given
            feed("-3");
            InputHandler inputHandler = new InputHandler();

            // when & then
            assertThatThrownBy(inputHandler::readAttemptCount)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("경주 횟수는 양의 정수여야 합니다.");
        }

        @Test
        @DisplayName("\"0\" -> 예외 발생")
        void zero_입력_예외_발생() {
            // given
            feed("0");
            InputHandler inputHandler = new InputHandler();

            // when & then
            assertThatThrownBy(inputHandler::readAttemptCount)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("경주 횟수는 양의 정수여야 합니다.");
        }

        @Test
        @DisplayName("\" 5 \"(앞뒤 공백) -> 예외 발생")
        void 앞뒤_공백_예외_발생() {
            // given
            feed(" 5 ");
            InputHandler inputHandler = new InputHandler();

            // when & then
            assertThatThrownBy(inputHandler::readAttemptCount)
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("경주 횟수는 양의 정수여야 합니다.");
        }
    }
}