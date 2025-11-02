package lotto.application;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.WinningLotto;

import java.util.List;

public class LottoGame {

    public LottoResult play(List<Lotto> lottos, WinningLotto winningLotto) {
        var result = new LottoResult();

        lottos.stream()
                .map(winningLotto::match)
                .forEach(result::addRank);

        return result;
    }
}
