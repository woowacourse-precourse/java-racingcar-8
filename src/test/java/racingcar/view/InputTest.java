package racingcar.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class InputTest
{
    private Validator validator;
    private Input input;

    @BeforeEach
    void setUp()
    {
        validator = new Validator();
        input = new Input();
    }

    @Test
    @DisplayName("입력이 빈 문자열의 경우")
    void 입력이_빈_문자열의_경우()
    {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> input.UserName())
                .withMessageContaining(ErrorMessage.ERROR.getMessage() + ErrorMessage.NOINPUT.getMessage());
    }

    @Nested
    @DisplayName("입력이 숫자가 아닌 경우")
    class 입력이_숫자가_아닌_경우
    {
        @Test
        @DisplayName("빈 문자열의 경우")
        void 숫자가_아닌_경우()
        {
            String data = "pobi";

            assertThatIllegalArgumentException()
                    .isThrownBy(() -> validator.parseNumber(data))
                    .withMessageContaining(ErrorMessage.ERROR.getMessage() + ErrorMessage.NOTNUMBER.getMessage());
        }

        @Test
        @DisplayName("모든 숫자가 존재")
        void 숫자인_경우()
        {
            String data = "5";

            int result = validator.parseNumber(data);

            assertThat(result).isEqualTo(5);
        }
    }

    @Nested
    @DisplayName("빈_문자열_검증")
    class 빈_문자열_검증
    {
        @Test
        @DisplayName("빈 문자열이 존재하는 경우")
        void 빈_문자열이_존재하는_경우()
        {
            String[] data = new String[3];

            data[0] = "";
            data[1] = "woni";
            data[2] = "jun";

            assertThatIllegalArgumentException()
                    .isThrownBy(() -> validator.hasEmptyString(data))
                    .withMessageContaining(ErrorMessage.ERROR.getMessage() + ErrorMessage.EMPTYSTRING.getMessage());
        }

        @Test
        @DisplayName("빈 문자열이 존재하지 않는 경우")
        void 빈_문자열이_존재하지_않는_경우()
        {
            String[] data = new String[3];

            data[0] = "pobi";
            data[1] = "woni";
            data[2] = "jun";

            boolean result = validator.hasEmptyString(data);

            assertThat(result).isTrue();
        }
    }


    @Nested
    @DisplayName("이름 수 검증")
    class 이름_수_검증
    {
        @Test
        @DisplayName("5글자 초과인 경우")
        void 다섯글자_초과인_경우()
        {
            String[] data = new String[3];

            data[0] = "pobi";
            data[1] = "woni";
            data[2] = "bloodmoon3929";

            assertThatIllegalArgumentException()
                    .isThrownBy(() -> validator.underFive(data))
                    .withMessageContaining(ErrorMessage.ERROR.getMessage() + ErrorMessage.UNDERFIVE.getMessage());
        }

        @Test
        @DisplayName("빈 문자열이 존재하지 않는 경우")
        void 빈_문자열이_존재하지_않는_경우()
        {
            String[] data = new String[3];

            data[0] = "pobi";
            data[1] = "woni";
            data[2] = "jun";

            boolean result = validator.underFive(data);

            assertThat(result).isTrue();
        }
    }

    @Nested
    @DisplayName("숫자가 음수인지 검증")
    class 숫자가_음수인지_검증
    {
        @Test
        @DisplayName("음수인 경우")
        void 음수인_경우()
        {
            int data = -3;

            assertThatIllegalArgumentException()
                    .isThrownBy(() -> validator.isNegative(data))
                    .withMessageContaining(ErrorMessage.ERROR.getMessage() + ErrorMessage.NEGATIVE.getMessage());
        }

        @Test
        @DisplayName("양수인 경우")
        void 양수인_경우()
        {
            int data = 3;

            boolean result = validator.isNegative(data);

            assertThat(result).isTrue();
        }
    }

    @Nested
    @DisplayName("중복 검증")
    class 중복_검증
    {
        @Test
        @DisplayName("중복인 경우")
        void 중복인_경우()
        {
            String[] data = new String[3];

            data[0] = "pobi";
            data[1] = "woni";
            data[2] = "pobi";

            assertThatIllegalArgumentException()
                    .isThrownBy(() -> validator.duplicationName(data))
                    .withMessageContaining(ErrorMessage.ERROR.getMessage() + ErrorMessage.DUPLICATION.getMessage());
        }

        @Test
        @DisplayName("중복이 없는 경우")
        void 중복이_없는_경우()
        {
            String[] data = new String[3];

            data[0] = "pobi";
            data[1] = "woni";
            data[2] = "jun";

            boolean result = validator.duplicationName(data);

            assertThat(result).isTrue();
        }
    }
}
