package racingcar;

import racingcar.controller.RacingController;

public class Application {
    public static void main(String[] args) {

        try {
            RacingController controller = new RacingController();
            controller.run();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }
}
