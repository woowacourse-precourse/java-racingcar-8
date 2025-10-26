package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.repository.RacingInfo;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingResultTest {

    @Test
    @DisplayName("자동차 이름과 이동 거리만큼의 '-'가 올바르게 출력된다")
    void printRacingMiddleResult_shouldPrintCorrectOutput() {
        // given
        RacingInfo info = RacingInfo.getInstance();
        info.saveCarNames(List.of("pobi", "crong", "honux"));
        info.increasePosition("pobi");   // pobi : -
        info.increasePosition("pobi");   // pobi : --
        info.increasePosition("crong");  // crong : -

        // 콘솔 출력 캡처 세팅
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // when
        RacingResult.printRacingMiddleResult(info);

        // then
        String output = outContent.toString().trim();
        assertThat(output).contains("pobi : --");
        assertThat(output).contains("crong : -");
        assertThat(output).contains("honux :"); // honux는 아직 0칸
    }
}
