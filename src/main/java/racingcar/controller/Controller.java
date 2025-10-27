package racingcar.controller;

import racingcar.domain.Car;
import racingcar.domain.RaceManager;
import racingcar.domain.Round;
import racingcar.view.Input;
import racingcar.view.Output;

import java.util.List;

public class Controller {
	private final Input input;
	private final Output output;

	public Controller(){
		this.input = new Input();
		this.output = new Output();
	}

	public void run(){
		List<Car> cars = input.inputCarNames();
		Round round = input.inputRoundCount();
		RaceManager raceManager = new RaceManager(cars);
		output.printResult();

		for (int i = 0; i < round.getTryCount(); i++) {
			raceManager.startRace();
			output.printRoundResult(cars);
		}

		List<Car> winners = raceManager.findWinner();
		output.printWinners(winners);
	}
}