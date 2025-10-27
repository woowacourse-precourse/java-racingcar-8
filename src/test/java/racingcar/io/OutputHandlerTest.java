package racingcar.io;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * OutputHandler 클래스의 테스트 클래스
 * 게임 결과 출력 기능을 테스트한다.
 */
public class OutputHandlerTest {

    @Test
    @DisplayName("자동차 이름과 위치를 올바른 형식으로 포맷팅해야 한다")
    void carPosition_정상_케이스() {
        // given
        String carName = "pobi";
        int position = 3;

        // when
        String result = OutputHandler.carPosition(carName, position);

        // then
        assertThat(result).isEqualTo("pobi : ---");
    }

    @Test
    @DisplayName("자동차 위치가 0일 때 빈 문자열을 반환해야 한다")
    void carPosition_위치_0() {
        // given
        String carName = "woni";
        int position = 0;

        // when
        String result = OutputHandler.carPosition(carName, position);

        // then
        assertThat(result).isEqualTo("woni : ");
    }

    @Test
    @DisplayName("자동차 위치가 5일 때 5개의 대시를 반환해야 한다")
    void carPosition_위치_5() {
        // given
        String carName = "jun";
        int position = 5;

        // when
        String result = OutputHandler.carPosition(carName, position);

        // then
        assertThat(result).isEqualTo("jun : -----");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 10})
    @DisplayName("다양한 위치에 대해 올바른 형식으로 포맷팅해야 한다")
    void carPosition_다양한_위치(int position) {
        // given
        String carName = "test";
        String expected = "test : " + "-".repeat(position);

        // when
        String result = OutputHandler.carPosition(carName, position);

        // then
        assertThat(result).isEqualTo(expected);
    }

    @Test
    @DisplayName("우승자 목록을 올바른 형식으로 포맷팅해야 한다")
    void winners_단독_우승() {
        // given
        List<String> winners = Arrays.asList("pobi");

        // when
        String result = OutputHandler.winners(winners);

        // then
        assertThat(result).isEqualTo("최종 우승자 : pobi");
    }

    @Test
    @DisplayName("공동 우승자를 올바른 형식으로 포맷팅해야 한다")
    void winners_공동_우승() {
        // given
        List<String> winners = Arrays.asList("pobi", "jun");

        // when
        String result = OutputHandler.winners(winners);

        // then
        assertThat(result).isEqualTo("최종 우승자 : pobi, jun");
    }

    @Test
    @DisplayName("3명의 공동 우승자를 올바른 형식으로 포맷팅해야 한다")
    void winners_3명_공동_우승() {
        // given
        List<String> winners = Arrays.asList("pobi", "woni", "jun");

        // when
        String result = OutputHandler.winners(winners);

        // then
        assertThat(result).isEqualTo("최종 우승자 : pobi, woni, jun");
    }

    @Test
    @DisplayName("라운드 결과를 올바른 형식으로 포맷팅해야 한다")
    void roundResult_정상_케이스() {
        // given
        List<String> carPositions = Arrays.asList("pobi : --", "woni : -", "jun : ---");

        // when
        String result = OutputHandler.roundResult(carPositions);

        // then
        String expected = "pobi : --\nwoni : -\njun : ---\n\n";
        assertThat(result).isEqualTo(expected);
    }

    @Test
    @DisplayName("빈 자동차 목록에 대해 빈 결과를 반환해야 한다")
    void roundResult_빈_목록() {
        // given
        List<String> carPositions = Arrays.asList();

        // when
        String result = OutputHandler.roundResult(carPositions);

        // then
        assertThat(result).isEqualTo("\n\n");
    }

    @Test
    @DisplayName("게임 시작 메시지를 올바르게 반환해야 한다")
    void message_게임_시작() {
        // when
        String result = OutputHandler.message("GAME_START");

        // then
        assertThat(result).isEqualTo("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    @Test
    @DisplayName("시도 횟수 입력 메시지를 올바르게 반환해야 한다")
    void message_시도_횟수() {
        // when
        String result = OutputHandler.message("ATTEMPT_COUNT");

        // then
        assertThat(result).isEqualTo("시도할 횟수는 몇 회인가요?");
    }

    @Test
    @DisplayName("실행 결과 시작 메시지를 올바르게 반환해야 한다")
    void message_실행_결과() {
        // when
        String result = OutputHandler.message("EXECUTION_RESULT");

        // then
        assertThat(result).isEqualTo("\n실행 결과");
    }

    @Test
    @DisplayName("알 수 없는 메시지 타입에 대해 빈 문자열을 반환해야 한다")
    void message_알_수_없는_타입() {
        // when
        String result = OutputHandler.message("UNKNOWN");

        // then
        assertThat(result).isEqualTo("");
    }

    @Test
    @DisplayName("null 메시지 타입에 대해 빈 문자열을 반환해야 한다")
    void message_null_타입() {
        // when
        String result = OutputHandler.message(null);

        // then
        assertThat(result).isEqualTo("");
    }

    @ParameterizedTest
    @ValueSource(strings = {"GAME_START", "ATTEMPT_COUNT", "EXECUTION_RESULT"})
    @DisplayName("유효한 메시지 타입들은 올바른 메시지를 반환해야 한다")
    void message_유효한_타입들(String messageType) {
        // when
        String result = OutputHandler.message(messageType);

        // then
        assertThat(result).isNotEmpty();
    }
}
