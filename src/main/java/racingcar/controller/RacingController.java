package racingcar.controller;

import racingcar.service.RacingService;
import java.util.List;
import racingcar.util.InputHandler;
import racingcar.domain.RacingGame;
import racingcar.domain.Car;

public class RacingController {

    private RacingService racingService;

    public RacingController(){
        this.racingService = new RacingService();
    }

    public void run() {
       try {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        List<String> carNames = InputHandler.getCarNames();
        
        System.out.println("시도할 횟수는 몇 회인가요?");
        int attempts = InputHandler.getAttempts();
        
        RacingGame racingGame = racingService.createRacingGame(carNames, attempts);
        racingService.playRacingGame(racingGame);

        List<Car> winners = racingService.getWinners(racingGame);
        racingService.printWinners(winners);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}   
