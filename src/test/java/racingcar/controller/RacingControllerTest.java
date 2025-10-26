package racingcar.controller;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.controller.RacingController;
import racingcar.controller.View;
import racingcar.service.RacingService;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RacingControllerTest  extends NsTest {

    @Test
    void doRacingGame_사용자_입출력_테스트() {
        assertSimpleTest(
                () -> {
                    // given & when
                    run("pobi,woni", "1"); // 입력값 (자동차 이름, 시도 횟수)

                    // then
                    assertThat(output())
                            .contains("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)")
                            .contains("시도할 횟수는 몇 회인가요?")
                            .contains("실행 결과")
                            .contains(" : ")
                            .contains("최종 우승자 : ");
                }
        );
    }

    @Test
    void doRacingGame_자동차_빈문자열_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("", "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void doRacingGame_시도횟수_빈문자열_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi", ""))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("입력이 비어있습니다.")
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {" ", " 1", "1 "})
    void doRacingGame_시도횟수_공백_예외_테스트(String text) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi", text))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("시도 횟수는 범위 내의 자연수여야합니다.")
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {",pobi", "pobi,"})
    void doRacingGame_쉼표_예외_테스트(String text) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(text, "1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void doRacingGame_시도횟수_숫자아님_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi", "s"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void doRacingGame_시도횟수_정수최대값초과_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi", "2147483648"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("시도 횟수는 범위 내의 자연수여야합니다.")
        );
    }

    @ParameterizedTest()
    @ValueSource(strings = {"-1", "0"})
    void doRacingGame_시도횟수_자연수아님_예외_테스트(String text) {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi", text))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessageContaining("시도 횟수는 범위 내의 자연수여야합니다.")
        );
    }

    @Test
    void doRacingGame_같은_자동차_입력불가_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("pobi,javaji,pobi", "2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain(){
        View view=new View();
        RacingService racingService=new RacingService();
        RacingController racingController = new RacingController(view,racingService);
        racingController.doRacingGame();
    }
}
