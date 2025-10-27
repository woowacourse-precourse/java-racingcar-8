package racingcar.controller;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.MovePolicy;
import racingcar.domain.RandomNumberSupplier;
import racingcar.domain.ThresholdMovePolicy;
import racingcar.service.RacingGameService;
import racingcar.service.RacingGameServiceImpl;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameControllerIntegrationTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream out;

    static final class FakeSupplier implements RandomNumberSupplier {
        private final int[] values;
        private int idx = 0;
        FakeSupplier(int... values) { this.values = values; }
        @Override public int next0to9() { return values[idx++]; }
    }

    @BeforeEach
    void setUp() {
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("통합: 이름과 시도 횟수를 받아 라운드별 결과와 최종 우승자를 출력한다")
    void controllerRunWith_printsRoundsAndWinners() {
        // given
        RacingGameService service = new RacingGameServiceImpl();
        MovePolicy policy = new ThresholdMovePolicy();
        // 자동차 3대, 2라운드 → 총 6개 난수: [pobi,woni,jun] x 2회
        RandomNumberSupplier supplier = new FakeSupplier(
                4, 3, 9,   // round 1: pobi(4, move), woni(3, stop), jun(9, move)
                5, 4, 0    // round 2: pobi(5, move), woni(4, move), jun(0, stop)
        );
        RacingGameController controller = new RacingGameController(service);

        // when
        controller.runWith("pobi,woni,jun", "2", supplier, policy);

        // then
        String nl = System.lineSeparator();
        String expected =
                nl + "실행 결과" + nl +
                        "pobi : -" + nl +
                        "woni : "  + nl +
                        "jun : -"  + nl +
                        nl +
                        "pobi : --" + nl +
                        "woni : -"   + nl +
                        "jun : -"    + nl +
                        nl +
                        "최종 우승자 : pobi" + nl;

        assertThat(out.toString()).isEqualTo(expected);
    }
}
