package racingcar;

import racingcar.Controller.CarController;
import racingcar.DTO.GameNumberDTO;
import racingcar.DTO.RacingCarListDTO;
import racingcar.Domain.RacingCar;
import racingcar.Service.CarService;
import racingcar.View.InputView;
import racingcar.View.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        CarService carService = new CarService();
        CarController carController = new CarController(carService);

        try {
            InputView.inputRacingCarNameView();
            String racingCarNames = carController.inputCarName();
            carController.createRacingCarList(racingCarNames);

            InputView.inputGameNumbersView();
            int gameNumbers = carController.inputGameNumbers();

            RacingCarListDTO racingCarListDTO = new RacingCarListDTO(carService.getRacingCarList());

            GameNumberDTO gameNumberDTO = new GameNumberDTO();
            gameNumberDTO.setGameNumbers(gameNumbers);

            carController.doCarRace(racingCarListDTO, gameNumberDTO);

            racingCarListDTO = new RacingCarListDTO(carService.getRacingCarList());

            List<RacingCar> winnerList = carController.getWinner(racingCarListDTO);

            OutputView.outputWinners(winnerList);
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
