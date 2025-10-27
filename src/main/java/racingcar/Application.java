package racingcar;

import racingcar.controller.RacingController;
import racingcar.repository.CarRepository;
import racingcar.service.RacingService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        CarRepository carRepository = new CarRepository();
        RacingService racingService = new RacingService(carRepository);

        RacingController racingController = new RacingController(inputView, outputView, racingService);
        try{
            racingController.run();
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

    }
}
