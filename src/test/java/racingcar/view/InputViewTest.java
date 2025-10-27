package racingcar.view;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InputViewTest extends NsTest {
    private static final String EXPECTED_CAR_NAME_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String EXPECTED_TRY_COUNT_MESSAGE = "시도할 횟수는 몇 회인가요?";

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
        assertThat(output()).contains(EXPECTED_CAR_NAME_MESSAGE);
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
        assertThat(output()).contains(EXPECTED_TRY_COUNT_MESSAGE);
    }

    @Override
    public void runMain() {
    }
}
