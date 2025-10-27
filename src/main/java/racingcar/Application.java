package racingcar;

import racingcar.Controller.RacingCarController;
import racingcar.Model.RandomNumberGenerator;
import racingcar.Utils.InputParser;
import racingcar.Utils.InputValidator;
import racingcar.View.ConsoleInput;
import racingcar.View.ConsoleOutput;
import racingcar.View.ConsoleView;

public class Application {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView(
                new ConsoleInput(),new ConsoleOutput());
        try {

            RacingCarController controller = new RacingCarController(
                    new InputParser(),
                    new InputValidator(),
                    new RandomNumberGenerator(),
                    view
            );

            controller.run();
        } catch (IllegalArgumentException e) {
            throw e;
//        } catch (Exception e) {
//            throw new IllegalArgumentException(
//                    "예상치 못한 오류가 발생했습니다: " + e.getMessage());
        } finally {
            view.closeConsole();
        }
    }
}
