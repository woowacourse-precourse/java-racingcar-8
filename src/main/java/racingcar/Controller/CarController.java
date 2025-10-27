package racingcar.Controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.DTO.GameNumberDTO;
import racingcar.DTO.RacingCarListDTO;
import racingcar.Domain.RacingCar;
import racingcar.Service.CarService;
import racingcar.Service.InputValidation;
import racingcar.View.OutputView;

import java.util.List;

public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    public String inputCarName() {
        String carNames = Console.readLine();
        InputValidation.checkIsEmpty(carNames);
        return carNames;
    }

    public void createRacingCarList(String racingCarNames) {
        carService.createRacingCars(racingCarNames);
        RacingCarListDTO racingCarListDTO = new RacingCarListDTO(carService.getRacingCarList());
        InputValidation.racingCarInputValidation(racingCarListDTO.getRacingCarListDTO());
    }

    public int inputGameNumbers() {
        String gameNumbersInput = Console.readLine();
        InputValidation.checkIsEmpty(gameNumbersInput);
        int gameNumbers = Integer.parseInt(gameNumbersInput);
        InputValidation.checkGameNumbers(gameNumbers);

        return gameNumbers;
    }

    public void doCarRace(RacingCarListDTO racingCarListDTO, GameNumberDTO gameNumberDTO) {
        OutputView.outputExecuteResultInfo();
        for (int i = 0; i < gameNumberDTO.getGameNumbers(); i++) {
            carService.doCarRace(racingCarListDTO.getRacingCarListDTO());

            RacingCarListDTO racingCarListDTO2 = new RacingCarListDTO(carService.getRacingCarList());

            OutputView.outputEachGame(racingCarListDTO2.getRacingCarListDTO());
        }
    }

    public List<RacingCar> getWinner(RacingCarListDTO racingCarListDTO) {
        return carService.getWinner(racingCarListDTO.getRacingCarListDTO());
    }
}
