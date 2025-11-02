package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WinningLottoTest {

    @DisplayName("당첨 번호와 보너스 번호로 당첨 로또를 생성한다")
    @Test
    void 당첨_로또_생성() {
        var winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var bonusNumber = LottoNumber.from(7);

        var winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        assertThat(winningLotto).isNotNull();
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    @Test
    void 보너스_번호_중복_예외() {
        var winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var bonusNumber = LottoNumber.from(6);

        assertThatThrownBy(() -> new WinningLotto(winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("로또의 당첨 등수를 판정한다 - 6개 일치")
    @Test
    void 일등_판정() {
        var winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var bonusNumber = LottoNumber.from(7);
        var winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        var lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var rank = winningLotto.match(lotto);

        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("로또의 당첨 등수를 판정한다 - 5개 일치 + 보너스")
    @Test
    void 이등_판정() {
        var winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var bonusNumber = LottoNumber.from(7);
        var winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        var lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        var rank = winningLotto.match(lotto);

        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("로또의 당첨 등수를 판정한다 - 5개 일치")
    @Test
    void 삼등_판정() {
        var winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var bonusNumber = LottoNumber.from(7);
        var winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        var lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8));
        var rank = winningLotto.match(lotto);

        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("로또의 당첨 등수를 판정한다 - 4개 일치")
    @Test
    void 사등_판정() {
        var winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var bonusNumber = LottoNumber.from(7);
        var winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        var lotto = new Lotto(List.of(1, 2, 3, 4, 8, 9));
        var rank = winningLotto.match(lotto);

        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("로또의 당첨 등수를 판정한다 - 3개 일치")
    @Test
    void 오등_판정() {
        var winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var bonusNumber = LottoNumber.from(7);
        var winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        var lotto = new Lotto(List.of(1, 2, 3, 8, 9, 10));
        var rank = winningLotto.match(lotto);

        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("로또의 당첨 등수를 판정한다 - 낙첨")
    @Test
    void 낙첨_판정() {
        var winningNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var bonusNumber = LottoNumber.from(7);
        var winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        var lotto = new Lotto(List.of(8, 9, 10, 11, 12, 13));
        var rank = winningLotto.match(lotto);

        assertThat(rank).isEqualTo(Rank.NONE);
    }
}
