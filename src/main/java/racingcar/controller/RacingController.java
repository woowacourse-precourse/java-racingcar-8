package racingcar.controller;

import java.util.ArrayList;
import java.util.List;

import racingcar.model.Car;
import racingcar.model.RacingGame;
import racingcar.service.InputHandleService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingController {
	
	public void start() {
		
		String names = InputView.inputCarNames();
		List<Car> cars = InputHandleService.parseAndValidateCars(names);
		int tryCount = InputHandleService.parseAndValidateTryCount(InputView.inputTryCount());
		
		RacingGame racingGame = new RacingGame(cars);
		for(int i = 0; i < tryCount; i++) {
			racingGame.playRound();
			OutputView.roundResultPrint(cars);
		}
		
		OutputView.winnerPrint(racingGame.selectWinner());
		
	}
	
}
