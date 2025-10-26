package racingcar;

import racingcar.controller.GameController;
import racingcar.model.service.GameService;
import racingcar.view.GameView;

public class Application {
    public static void main(String[] args) {
        GameView view = new GameView();
        GameService service = new GameService();
        GameController controller = new GameController(view, service);
        controller.run();
    }
}
