package racingcar.controller;

import racingcar.domain.Car;
import racingcar.service.RacingCarService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;
import java.util.stream.IntStream;

public class RacingCarController {
    private final InputView inputView;
    private final OutputView outputView;
    private final RacingCarService racingCarService;

    public RacingCarController(InputView inputView, OutputView outputView, RacingCarService racingCarService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.racingCarService = racingCarService;
    }

    public void start() {
        String inputName = inputView.scanInputName();
        int Count = inputView.scanInputCount();

        List<Car> cars = racingCarService.parseCarName(inputName);

        System.out.println("실행결과");

        IntStream.range(0, Count)
                        .forEach(i ->{
                            racingCarService.moveCars(cars);
                            outputView.printProcess(cars);
                        });

        List<Car> winnerCandidate = racingCarService.findWinners(cars);
        outputView.printWinner(winnerCandidate);
    }
}


