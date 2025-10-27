package racingcar.view.impl;

import camp.nextstep.edu.missionutils.Console;
import racingcar.view.IOHandler;

/**
 * 콘솔을 통해 입출력을 수행하는 IOHandler 구현체.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.27
 */
public class ConsoleIOHandler implements IOHandler {

    @Override
    public String readCarNames() {
        System.out.println(PROMPT_CAR_NAMES);
        return Console.readLine();
    }

    @Override
    public String readRounds() {
        System.out.println(PROMPT_ROUNDS);
        return Console.readLine();
    }
}
