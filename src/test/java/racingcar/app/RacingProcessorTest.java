package racingcar.app;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static racingcar.exception.ExceptionMessage.INPUT_ROUND_COUNT_IS_INVALID;
import static racingcar.exception.ExceptionMessage.INVALID_CAR_NAME;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.io.FakeConsoleIO;
import racingcar.policy.NumberGenerator;
import racingcar.policy.fake.FixNumberGenerator;
import racingcar.policy.fake.SequenceNumberGenerator;
import racingcar.policy.impl.DefaultMovePolicy;

class RacingProcessorTest {

    private FakeConsoleIO fakeConsoleIO;

    @BeforeEach
    void setUp() {
        fakeConsoleIO = new FakeConsoleIO();
    }

    @Test
    @DisplayName("모든 자동차가 항상 전진하는 경우, 모두가 최종 우승자가 된다.")
    void always_move_forward_test() {
        // given
        fakeConsoleIO.addInput("pobi,woni,jun");
        fakeConsoleIO.addInput("1");

        // when
        RacingProcessor.run(fakeConsoleIO, new FixNumberGenerator(4), new DefaultMovePolicy());

        // then
        String output = fakeConsoleIO.getOutput();
        assertThat(output).contains("pobi : -", "woni : -", "jun : -", "최종 우승자 : pobi, woni, jun");
    }

    @Test
    @DisplayName("모든 자동차가 항상 멈추는 경우, 모두가 한 칸도 전진하지 않는다.")
    void always_stop_test() {
        // given
        fakeConsoleIO.addInput("pobi,woni,jun");
        fakeConsoleIO.addInput("1");

        // when
        RacingProcessor.run(fakeConsoleIO, new FixNumberGenerator(3), new DefaultMovePolicy());

        // then
        String output = fakeConsoleIO.getOutput();
        assertThat(output).contains("pobi : ", "woni : ", "jun : ", "최종 우승자 : pobi, woni, jun");
    }

    @Test
    @DisplayName("이름이 5자를 초과하면 예외가 발생한다.")
    void name_length_exception_test() {
        // given
        fakeConsoleIO.addInput("pobi,woni,jun,longname");
        fakeConsoleIO.addInput("1");

        // when & then
        assertThatThrownBy(() -> RacingProcessor.run(fakeConsoleIO, new FixNumberGenerator(4), new DefaultMovePolicy()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INVALID_CAR_NAME);
    }

    @Test
    @DisplayName("시도 횟수가 숫자가 아니면 예외가 발생한다.")
    void tries_format_exception_test() {
        // given
        fakeConsoleIO.addInput("pobi,woni,jun");
        fakeConsoleIO.addInput("a");

        // when & then
        assertThatThrownBy(() -> RacingProcessor.run(fakeConsoleIO, new FixNumberGenerator(4), new DefaultMovePolicy()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(INPUT_ROUND_COUNT_IS_INVALID);
    }

    @Test
    @DisplayName("복합 이동 테스트: 2라운드 후 pobi, jun이 최종 우승자가 된다.")
    void complex_move_test() {
        // given
        fakeConsoleIO.addInput("pobi,woni,jun");
        fakeConsoleIO.addInput("2");
        // pobi: 4, 4 (전진, 전진)
        // woni: 3, 3 (정지, 정지)
        // jun:  4, 4 (전진, 전진)
        NumberGenerator sequenceGenerator = new SequenceNumberGenerator(List.of(4, 3, 4, 4, 3, 4));

        // when
        RacingProcessor.run(fakeConsoleIO, sequenceGenerator, new DefaultMovePolicy());

        // then
        String output = fakeConsoleIO.getOutput();
        assertThat(output)
                .contains("실행 결과")
                .contains("pobi : -\nwoni : \njun : -\n")
                .contains("pobi : --\nwoni : \njun : --\n")
                .contains("최종 우승자 : pobi, jun");
    }
}
