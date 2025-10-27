// src/main/java/racingcar/Application.java
package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.controller.RacingGameController;

public class Application {
    public static void main(String[] args) {
        try {
            new RacingGameController().run();   // 예외를 잡지 말고 그대로 던지게 둠
        } finally {
            Console.close();                    // 자원 정리 (예외가 나도 실행됨)
        }
    }
}

