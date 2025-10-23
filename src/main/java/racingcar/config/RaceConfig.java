package racingcar.config;

import racingcar.controller.RaceController;
import racingcar.model.car.CarDtoMapper;
import racingcar.model.delimiter.DelimiterProvider;
import racingcar.model.delimiter.DelimiterProviderImpl;
import racingcar.model.race.ForwardDecider;
import racingcar.model.input.InputSplitter;
import racingcar.model.input.InputSplitterImpl;
import racingcar.model.race.RaceAnalyzer;
import racingcar.model.race.RaceAnalyzerImpl;
import racingcar.model.race.RaceProgressManager;
import racingcar.model.race.RaceProgressManagerImpl;
import racingcar.model.race.RandomForwardDecider;
import racingcar.view.InputView;
import racingcar.view.OutputView;
import racingcar.view.RacingInputView;
import racingcar.view.RacingOutputView;

public class RaceConfig {
    // Constants
    private static final int FORWARD_DECIDE_LOWER_BOUND = 0;
    private static final int FORWARD_DECIDE_UPPER_BOUND = 9;
    private static final int FORWARD_DECIDE_LEAST_TO_FORWARD = 4;

    // Models
    private final CarDtoMapper carDtoMapper = new CarDtoMapper();
    private final DelimiterProvider delimiterProvider = new DelimiterProviderImpl();
    private final InputSplitter inputSplitter = new InputSplitterImpl(delimiterProvider);

    // Racing Models
    private final ForwardDecider forwardDecider = new RandomForwardDecider(
            FORWARD_DECIDE_LOWER_BOUND,
            FORWARD_DECIDE_UPPER_BOUND,
            FORWARD_DECIDE_LEAST_TO_FORWARD
    );
    private final RaceProgressManager raceProgressManager = new RaceProgressManagerImpl(forwardDecider);
    private final RaceAnalyzer raceAnalyzer = new RaceAnalyzerImpl();

    // Views
    private final InputView inputView = new RacingInputView();
    private final OutputView outputView = new RacingOutputView(delimiterProvider);

    // Controller
    private final RaceController raceController = new RaceController(
            inputView,
            outputView,
            inputSplitter,
            carDtoMapper,
            raceProgressManager,
            raceAnalyzer
    );

    public RaceController raceController() {
        return raceController;
    }
}
