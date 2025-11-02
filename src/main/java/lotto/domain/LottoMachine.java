package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import java.util.stream.IntStream;

public class LottoMachine {
    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_LOTTO_NUMBER = 1;
    private static final int MAX_LOTTO_NUMBER = 45;
    private static final int LOTTO_NUMBER_COUNT = 6;

    public List<Lotto> issue(Money purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        var count = calculateLottoCount(purchaseAmount);
        return generateLottos(count);
    }

    private void validatePurchaseAmount(Money purchaseAmount) {
        if (!purchaseAmount.isDivisibleBy(LOTTO_PRICE)) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    private int calculateLottoCount(Money purchaseAmount) {
        return purchaseAmount.divideBy(LOTTO_PRICE);
    }

    private List<Lotto> generateLottos(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> generateLotto())
                .toList();
    }

    private Lotto generateLotto() {
        var numbers = Randoms.pickUniqueNumbersInRange(
                MIN_LOTTO_NUMBER,
                MAX_LOTTO_NUMBER,
                LOTTO_NUMBER_COUNT
        );
        return new Lotto(numbers);
    }
}
