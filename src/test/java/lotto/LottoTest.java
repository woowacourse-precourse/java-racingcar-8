package lotto;

import lotto.domain.Lotto;
import lotto.domain.LottoNumber;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호의 개수가 6개 미만이면 예외가 발생한다")
    @Test
    void 로또_번호의_개수가_6개_미만이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("유효한 6개의 번호로 로또를 생성한다")
    @Test
    void 유효한_번호로_로또_생성() {
        var lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.getNumbers()).hasSize(6);
    }

    @DisplayName("로또 번호는 정렬되어 있다")
    @Test
    void 로또_번호는_정렬되어_있다() {
        var lotto = new Lotto(List.of(6, 5, 4, 3, 2, 1));

        var numbers = lotto.getNumbers();
        assertThat(numbers).containsExactly(
                LottoNumber.from(1),
                LottoNumber.from(2),
                LottoNumber.from(3),
                LottoNumber.from(4),
                LottoNumber.from(5),
                LottoNumber.from(6)
        );
    }

    @DisplayName("다른 로또 번호와 일치하는 개수를 계산한다")
    @Test
    void 일치_개수_계산() {
        var lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        var winningNumbers = List.of(
                LottoNumber.from(1),
                LottoNumber.from(2),
                LottoNumber.from(3),
                LottoNumber.from(7),
                LottoNumber.from(8),
                LottoNumber.from(9)
        );

        var matchCount = lotto.countMatches(winningNumbers);

        assertThat(matchCount).isEqualTo(3);
    }

    @DisplayName("특정 번호를 포함하는지 확인한다")
    @Test
    void 특정_번호_포함_여부_확인() {
        var lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        assertThat(lotto.contains(LottoNumber.from(1))).isTrue();
        assertThat(lotto.contains(LottoNumber.from(7))).isFalse();
    }
}
