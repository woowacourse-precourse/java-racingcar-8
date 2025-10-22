package racingcar.config;

import racingcar.controller.RaceController;
import racingcar.model.DelimiterProvider;
import racingcar.model.DelimiterProviderImpl;
import racingcar.model.ForwardDecider;
import racingcar.model.InputSplitter;
import racingcar.model.InputSplitterImpl;
import racingcar.model.RaceAnalyzer;
import racingcar.model.RaceAnalyzerImpl;
import racingcar.model.RaceProgressManager;
import racingcar.model.RaceProgressManagerImpl;
import racingcar.model.RandomForwardDecider;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.view.RacingInputView;
import racingcar.view.RacingOutputView;

public class RaceConfig {
    private static final int FORWARD_DECIDE_LOWER_BOUND = 0;
    private static final int FORWARD_DECIDE_UPPER_BOUND = 9;
    private static final int FORWARD_DECIDE_LEAST_TO_FORWARD = 4;

    private final RaceAnalyzer raceAnalyzer = new RaceAnalyzerImpl();

    private final DelimiterProvider delimiterProvider = new DelimiterProviderImpl();

    private final InputSplitter inputSplitter = new InputSplitterImpl(delimiterProvider);

    private final ForwardDecider forwardDecider = new RandomForwardDecider(
            FORWARD_DECIDE_LOWER_BOUND,
            FORWARD_DECIDE_UPPER_BOUND,
            FORWARD_DECIDE_LEAST_TO_FORWARD
    );

    private final RaceProgressManager raceProgressManager = new RaceProgressManagerImpl(forwardDecider);

    private final InputView inputView = new RacingInputView();

    private final OutputView outputView = new RacingOutputView(delimiterProvider);

    private final RaceController raceController = new RaceController(
            inputView,
            outputView,
            inputSplitter,
            raceProgressManager,
            raceAnalyzer
    );

    public RaceController raceController() {
        return raceController;
    }
}
