package racingcar;

import racingcar.controller.RaceController;

public class Application {
    public static void main(String[] args) {
        try {
            RaceController raceController = new RaceController();
            raceController.run();
        } catch (Exception e) {
            System.out.println(">>> Error: " + e.getMessage());
        }

    }
}
