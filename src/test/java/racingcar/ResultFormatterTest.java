package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.CarSnapshot;

import java.util.Arrays;
import java.util.List;
import racingcar.io.ResultFormatter;

import static org.assertj.core.api.Assertions.*;

class ResultFormatterTest {

    @Test
    @DisplayName("CarSnapshot 리스트를 라운드 출력 문자열로 변환한다")
    void shouldFormatRoundSnapshotsCorrectly() {
        List<CarSnapshot> snapshots = Arrays.asList(
                new CarSnapshot("pobi", 3),
                new CarSnapshot("jun", 1)
        );

        List<String> result = ResultFormatter.formatRoundSnapshots(snapshots);

        assertThat(result).containsExactly(
                "pobi : ---",
                "jun : -"
        );
    }

    @Test
    @DisplayName("우승자 이름 리스트를 '최종 우승자 : pobi, jun' 형태로 변환한다")
    void shouldFormatWinnersCorrectly() {
        List<String> winners = Arrays.asList("pobi", "jun");

        String formatted = ResultFormatter.formatWinners(winners);

        assertThat(formatted).isEqualTo("최종 우승자 : pobi, jun");
    }

    @Test
    @DisplayName("단일 우승자는 쉼표 없이 출력한다")
    void shouldFormatSingleWinnerWithoutComma() {
        List<String> winners = List.of("pobi");

        String formatted = ResultFormatter.formatWinners(winners);

        assertThat(formatted).isEqualTo("최종 우승자 : pobi");
    }

    @Test
    @DisplayName("이름에 공백이 포함되어도 그대로 반영된다")
    void shouldKeepSpacesInNames() {
        List<String> winners = Arrays.asList("po bi", "we we");

        String formatted = ResultFormatter.formatWinners(winners);

        assertThat(formatted).isEqualTo("최종 우승자 : po bi, we we");
    }
}
