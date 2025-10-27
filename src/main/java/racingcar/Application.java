package racingcar;

import racingcar.controller.CarRace;

public class Application {
    public static void main(String[] args) {
        CarRace carRace = new CarRace();

        carRace.receiveCarNamesInput();
        carRace.receiveCarRaceAttemptCountInput();
        carRace.makeCarObjects();
        carRace.doRace();
        carRace.setWinnerCarNames();
        carRace.printWinnerCarNames();
    }
}
