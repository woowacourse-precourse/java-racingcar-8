package racingcar.view;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InputViewTest extends NsTest {
    private InputView inputView;

    @BeforeEach
    void setUp() {
        this.inputView = new InputView();
    }

    @Test
    void 자동차_이름_읽기_테스트() {
        //given
        String input = "pobi,woni";
        run(input);

        //when
        String result = inputView.readCarNames();

        //then
        assertThat(result).isEqualTo(input);
        assertThat(output()).contains("경주할 자동차 이름을 입력하세요.");
    }

    @Test
    void 시도_횟수_읽기_테스트() {
        //given
        String input = "5";
        run(input);

        //when
        String result = inputView.readTryCount();

        //then
        assertThat(result).isEqualTo(input);
        assertThat(output()).contains("시도할 횟수는 몇 회인가요?");
    }

    @Override
    protected void runMain() {
    }
}
