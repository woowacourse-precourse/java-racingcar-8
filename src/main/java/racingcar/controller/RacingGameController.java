package racingcar.controller;

import racingcar.io.InputView;
import racingcar.io.OutputView;
import racingcar.io.ResultFormatter;
import racingcar.domain.Race;
import racingcar.domain.Cars;
import racingcar.domain.MoveRule;
import racingcar.domain.WinnerResolver;
import racingcar.domain.generator.NumberGenerator;

public class RacingGameController {

    private final InputView inputView;
    private final OutputView outputView;
    private final ResultFormatter resultFormatter;
    private final NumberGenerator numberGenerator;
    private final MoveRule moveRule;
    private final WinnerResolver winnerResolver;

    public RacingGameController(
            InputView inputView,
            OutputView outputView,
            ResultFormatter resultFormatter,
            NumberGenerator numberGenerator,
            MoveRule moveRule,
            WinnerResolver winnerResolver
    ) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.resultFormatter = resultFormatter;
        this.numberGenerator = numberGenerator;
        this.moveRule = moveRule;
        this.winnerResolver = winnerResolver;
    }

    public void run() {
        // TODO: 전체 흐름 구현하기
        // 1. 자동차 이름 입력 & 검증
        // 2. 시도 횟수 입력 & 검증
        // 3. Race 생성 및 실행
        // 4. 라운드별 결과 출력
        // 5. 우승자 결정 및 출력
    }
}
