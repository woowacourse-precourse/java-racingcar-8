package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class RankTest {

    @DisplayName("일치 개수와 보너스 일치 여부로 등수를 판정한다")
    @ParameterizedTest
    @CsvSource({
            "6, false, FIRST",
            "5, true, SECOND",
            "5, false, THIRD",
            "4, false, FOURTH",
            "3, false, FIFTH"
    })
    void 등수_판정(int matchCount, boolean bonusMatch, Rank expectedRank) {
        var rank = Rank.from(matchCount, bonusMatch);

        assertThat(rank).isEqualTo(expectedRank);
    }

    @DisplayName("2개 이하 일치는 낙첨이다")
    @ParameterizedTest
    @CsvSource({
            "2, false",
            "1, false",
            "0, false",
            "2, true"
    })
    void 낙첨_판정(int matchCount, boolean bonusMatch) {
        var rank = Rank.from(matchCount, bonusMatch);

        assertThat(rank).isEqualTo(Rank.NONE);
    }

    @DisplayName("등수별 상금을 확인한다")
    @Test
    void 등수별_상금() {
        assertThat(Rank.FIRST.getPrizeMoney()).isEqualTo(Money.from(2_000_000_000));
        assertThat(Rank.SECOND.getPrizeMoney()).isEqualTo(Money.from(30_000_000));
        assertThat(Rank.THIRD.getPrizeMoney()).isEqualTo(Money.from(1_500_000));
        assertThat(Rank.FOURTH.getPrizeMoney()).isEqualTo(Money.from(50_000));
        assertThat(Rank.FIFTH.getPrizeMoney()).isEqualTo(Money.from(5_000));
        assertThat(Rank.NONE.getPrizeMoney()).isEqualTo(Money.from(0));
    }

    @DisplayName("당첨 여부를 확인한다")
    @Test
    void 당첨_여부_확인() {
        assertThat(Rank.FIRST.isWinning()).isTrue();
        assertThat(Rank.SECOND.isWinning()).isTrue();
        assertThat(Rank.THIRD.isWinning()).isTrue();
        assertThat(Rank.FOURTH.isWinning()).isTrue();
        assertThat(Rank.FIFTH.isWinning()).isTrue();
        assertThat(Rank.NONE.isWinning()).isFalse();
    }
}
