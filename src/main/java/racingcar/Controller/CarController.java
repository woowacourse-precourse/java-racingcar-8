package racingcar.Controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.DTO.GameNumberDTO;
import racingcar.DTO.RacingCarListDTO;
import racingcar.Domain.RacingCar;
import racingcar.Service.CarService;
import racingcar.Service.InputValidation;

import java.util.List;

public class CarController {
    private final CarService carService;

    public CarController(CarService carService){
        this.carService = carService;
    }

    public String inputCarName(){
        String carNames = Console.readLine();
        InputValidation.checkIsEmpty(carNames);
        return carNames;
    }

    public void createRacingCarList(String racingCarNames){
        carService.createRacingCars(racingCarNames);
        RacingCarListDTO racingCarListDTO = new RacingCarListDTO();
        racingCarListDTO.setRacingCarListDTO(carService.getRacingCarList());
        InputValidation.racingCarInputValidation(racingCarListDTO.getRacingCarListDTO());
    }

    public int inputGameNumbers(){
        String gameNumbersInput = Console.readLine();
        return Integer.parseInt(gameNumbersInput);
    }

    public void doCarRacing(RacingCarListDTO racingCarListDTO, GameNumberDTO gameNumberDTO){
        carService.doRace(racingCarListDTO.getRacingCarListDTO(), gameNumberDTO.getGameNumbers());
    }

    public List<RacingCar> getWinner(RacingCarListDTO racingCarListDTO){
        return carService.getWinner(racingCarListDTO.getRacingCarListDTO());
    }
}
