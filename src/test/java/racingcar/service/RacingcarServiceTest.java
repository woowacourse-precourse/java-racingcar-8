package racingcar.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RacingcarServiceTest {
    RacingcarService racingcarService = new RacingcarService();
    @Test
    void 빈_문자열_입력시_예외_처리() {
        String names = "";

        assertThatThrownBy(() -> racingcarService.getResult(names, "1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차는 반드시 하나 이상 있어야 합니다.");
    }

    @Test
    void 시도_횟수_입력_정상() {
        String names = "aaa,bbb,ccc";
        String count = "1";

        // 만약 count가 2 이상일 시 오류 발생
        assertThat(racingcarService.getResult(names, count).toString())
                .containsOnlyOnce("aaa : ")
                .containsOnlyOnce("bbb : ")
                .containsOnlyOnce("ccc : ");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "asdf", "0.1", "!@#", "-1", "0"})
    void 양수_제외_횟수_입력시_예외_처리(String input) {
        String names = "aaa,bbb,ccc";

        assertThatThrownBy(() -> racingcarService.getResult(names, input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("횟수는 양수만 입력 가능합니다.");
    }

}
