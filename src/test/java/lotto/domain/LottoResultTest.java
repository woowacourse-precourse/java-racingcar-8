package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class LottoResultTest {

    @DisplayName("당첨 결과를 생성한다")
    @Test
    void 당첨_결과_생성() {
        var result = new LottoResult();

        assertThat(result).isNotNull();
    }

    @DisplayName("등수를 추가한다")
    @Test
    void 등수_추가() {
        var result = new LottoResult();

        result.addRank(Rank.FIRST);
        result.addRank(Rank.FIFTH);
        result.addRank(Rank.FIFTH);

        assertThat(result.getCountByRank(Rank.FIRST)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.FIFTH)).isEqualTo(2);
    }

    @DisplayName("총 상금을 계산한다")
    @Test
    void 총_상금_계산() {
        var result = new LottoResult();
        result.addRank(Rank.FIFTH);
        result.addRank(Rank.FIFTH);
        result.addRank(Rank.FOURTH);

        var totalPrize = result.calculateTotalPrize();

        assertThat(totalPrize).isEqualTo(Money.from(60_000));
    }

    @DisplayName("등수별 통계를 가져온다")
    @Test
    void 등수별_통계() {
        var result = new LottoResult();
        result.addRank(Rank.FIRST);
        result.addRank(Rank.THIRD);
        result.addRank(Rank.FIFTH);
        result.addRank(Rank.FIFTH);
        result.addRank(Rank.NONE);

        var statistics = result.getStatistics();

        assertThat(statistics).containsEntry(Rank.FIRST, 1);
        assertThat(statistics).containsEntry(Rank.THIRD, 1);
        assertThat(statistics).containsEntry(Rank.FIFTH, 2);
        assertThat(statistics.get(Rank.NONE)).isEqualTo(1);
    }

    @DisplayName("당첨되지 않은 등수는 0개로 표시된다")
    @Test
    void 미당첨_등수는_영개() {
        var result = new LottoResult();
        result.addRank(Rank.FIFTH);

        assertThat(result.getCountByRank(Rank.FIRST)).isEqualTo(0);
        assertThat(result.getCountByRank(Rank.SECOND)).isEqualTo(0);
        assertThat(result.getCountByRank(Rank.THIRD)).isEqualTo(0);
        assertThat(result.getCountByRank(Rank.FOURTH)).isEqualTo(0);
    }
}