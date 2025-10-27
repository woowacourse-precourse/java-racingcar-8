package racingcar;

import racingcar.config.ApplicationConfig;
import racingcar.controller.GameManager;

public class Application {
    public static void main(String[] args) {
        ApplicationConfig instance = ApplicationConfig.getInstance();
        GameManager gameManager = instance.gameManager();
        gameManager.start();
    }
}
