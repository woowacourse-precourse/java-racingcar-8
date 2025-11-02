package lotto.application;

import lotto.domain.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoGameTest {

    @DisplayName("여러 로또의 당첨 결과를 판정한다")
    @Test
    void 당첨_결과_판정() {
        var lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(1, 2, 3, 4, 5, 7)),
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),
                new Lotto(List.of(11, 12, 13, 14, 15, 16))
        );
        var winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var bonusNumber = LottoNumber.from(7);
        var winningLotto = new WinningLotto(winningNumbers, bonusNumber);
        var game = new LottoGame();

        var result = game.play(lottos, winningLotto);

        assertThat(result.getCountByRank(Rank.FIRST)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.SECOND)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.FIFTH)).isEqualTo(1);
        assertThat(result.getCountByRank(Rank.NONE)).isEqualTo(1);
    }

    @DisplayName("당첨 결과로부터 총 상금을 계산한다")
    @Test
    void 총_상금_계산() {
        var lottos = List.of(
                new Lotto(List.of(1, 2, 3, 8, 9, 10)),
                new Lotto(List.of(1, 2, 3, 11, 12, 13))
        );
        var winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var bonusNumber = LottoNumber.from(7);
        var winningLotto = new WinningLotto(winningNumbers, bonusNumber);
        var game = new LottoGame();

        var result = game.play(lottos, winningLotto);
        var totalPrize = result.calculateTotalPrize();

        assertThat(totalPrize).isEqualTo(Money.from(10_000));
    }
}
