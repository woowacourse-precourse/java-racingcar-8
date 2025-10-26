package racingcar.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.repository.RacingInfo;
import racingcar.service.InputTimesVerification;
import racingcar.service.InputCarNamesVerification;
import racingcar.service.RaceStarting;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RacingGameTest {
    @Test
    @DisplayName("자동차 이름과 횟수를 입력받고 레이스를 진행하면 중간 결과가 출력된다")
    void raceIntegration_shouldPrintResults() {
        // given
        List<String> carNames = List.of("pobi", "crong", "honux");
        String timesInput = "3";

        // 입력 검증 (예외 없이 통과해야 함)
        InputCarNamesVerification.inputCarsNameAllVerification(carNames);
        InputTimesVerification.inputTimesAllVerification(timesInput);

        // 데이터 저장
        RacingInfo info = RacingInfo.getInstance();
        info.saveCarNames(carNames);
        info.saveTimes(Integer.parseInt(timesInput));

        // 콘솔 출력 캡처
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // when
        RaceStarting race = new RaceStarting(info);
        race.race();

        // then
        String output = outContent.toString();
        System.out.println(output); // (확인용)
        assertThat(output).contains("실행 결과");
        assertThat(output).contains("pobi :");
        assertThat(output).contains("crong :");
        assertThat(output).contains("honux :");
    }

}