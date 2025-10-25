package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.CarDto;
import racingcar.service.RacingCarService;
import racingcar.valid.InputValidatorFacade;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

import static racingcar.view.InputView.CAR_NAME_READ_COMMENT;
import static racingcar.view.InputView.MOVE_COUNT_READ_COMMENT;
import static racingcar.view.OutputView.MOVE_RESULT_COMMENT;

public class RacingCarController {

    private final InputView inputView;
    private final OutputView outputView;

    private final InputValidatorFacade inputValidatorFacade;

    private final RacingCarService racingCarService;

    public RacingCarController(InputView inputView, OutputView outputView, InputValidatorFacade inputValidatorFacade, RacingCarService racingCarService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputValidatorFacade = inputValidatorFacade;
        this.racingCarService = racingCarService;
    }

    public void run() {

        String readCarName = inputView.input(CAR_NAME_READ_COMMENT);
        inputValidatorFacade.carNameValid(readCarName);

        String readMoveCount = inputView.input(MOVE_COUNT_READ_COMMENT);
        inputValidatorFacade.moveCountValid(readMoveCount);

        racingCarService.racingGameSet(readCarName);

        System.out.println("\n" + MOVE_RESULT_COMMENT);
        for (int i = 0; i < Integer.parseInt(readMoveCount); i++) {
            List<Car> cars = racingCarService.move();
            List<CarDto> carDtoList = getCarDtoList(cars);
            outputView.moveResult(carDtoList);
        }

        List<Car> gameResult = racingCarService.getGameResult();
        List<CarDto> carDtoList = getCarDtoList(gameResult);
        outputView.winner(carDtoList);
    }

    private List<CarDto> getCarDtoList(List<Car> cars) {
        return cars.stream()
                .map(Car::carDto)
                .toList();
    }
}
