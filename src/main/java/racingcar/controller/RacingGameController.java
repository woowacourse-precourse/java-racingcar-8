package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.RacingGameService;
import racingcar.factory.CarFactory;
import racingcar.parser.CarNameParser;
import racingcar.strategy.MoveStrategy;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RacingGameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final CarFactory carFactory;
    private final CarNameParser carNameParser;
    private final MoveStrategy moveStrategy;

    public RacingGameController(InputView inputView, OutputView outputView, CarFactory carFactory, CarNameParser carNameParser, MoveStrategy moveStrategy) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.carFactory = carFactory;
        this.carNameParser = carNameParser;
        this.moveStrategy = moveStrategy;
    }

    public void run() {
        // 자동차 이름 입력
        String carNamesInput = inputView.inputCarNames();
        List<String> carNames = carNameParser.parse(carNamesInput);
        
        // 자동차 생성
        List<Car> cars = carFactory.createCars(carNames);
        RacingGameService racingGameService = new RacingGameService(cars,moveStrategy);
        
        // 라운드 수 입력 및 검증
        int roundCount = inputView.inputRoundCount();
        validateRoundCount(roundCount);
        
        // 실행 결과 출력
        outputView.printHead();
        
        // 입력받은 라운드만큼 게임 실행
        for (int i=0; i<roundCount; i++) {
            racingGameService.playRound();
            outputView.printResult(racingGameService.getCars());
        }
        
        // 최종 우승자 출력
        List<String> winners = racingGameService.getWinners();
        outputView.printWinners(winners);
    }

    private void validateRoundCount(int roundCount){
        if(roundCount<=0){
            throw new IllegalArgumentException("횟수는 양수여야 합니다");
        }
    }
}
