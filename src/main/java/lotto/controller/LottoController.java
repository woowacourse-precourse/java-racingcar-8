package lotto.controller;

import lotto.application.LottoGame;
import lotto.domain.*;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.function.Supplier;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;
    private final LottoGame lottoGame;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.lottoMachine = new LottoMachine();
        this.lottoGame = new LottoGame();
    }

    public void run() {
        var purchaseAmount = retryOnException(inputView::readPurchaseAmount);
        var lottos = retryOnException(() -> lottoMachine.issue(purchaseAmount));

        outputView.printPurchaseCount(lottos.size());
        outputView.printLottos(lottos);

        var winningLotto = createWinningLotto();
        var result = lottoGame.play(lottos, winningLotto);

        outputView.printStatistics(result, purchaseAmount);
    }

    private WinningLotto createWinningLotto() {
        var winningNumbers = retryOnException(this::createWinningNumbers);
        var bonusNumber = retryOnException(inputView::readBonusNumber);
        return retryOnException(() -> new WinningLotto(winningNumbers, bonusNumber));
    }

    private Lotto createWinningNumbers() {
        var numbers = inputView.readWinningNumbers();
        return new Lotto(numbers);
    }

    private <T> T retryOnException(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
