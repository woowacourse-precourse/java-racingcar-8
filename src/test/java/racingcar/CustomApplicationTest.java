package racingcar;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CustomApplicationTest extends NsTest {

    @DisplayName("예외 케이스 테스트 -  잘못된 자동차 이름")
    @ParameterizedTest
    @ValueSource(strings = {
            "",                     // 이름 입력 X
            "pobi,,jun",            // 이름 입력 X
            "pobipobi, woni",       // 이름 5자 초과
            "pobi,woni,pobi",       // 중복 이름
            "pobi#,woni"            // 특수문자 사용
    })
    void invalidNameTest(String names) {
        // given
        // when
        // then
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(names, "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @DisplayName("예외 케이스 테스트 -  잘못된 시도 횟수")
    @ParameterizedTest
    @ValueSource(strings = {
            "0",
            "-1",
            "1001",
            "10.1",
    })
    void invalidRoundNumberTest(String maxRound) {
        // given
        // when
        // then
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,woni,jun", maxRound))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
