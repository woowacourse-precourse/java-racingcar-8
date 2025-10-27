package racingcar;

import racingcar.input.ConsoleReader;
import racingcar.input.Input;
import racingcar.input.Reader;

public class Application {
    public static void main(String[] args) {
        Reader reader = new ConsoleReader();
        Input input = Input.inputProcess(reader);
        // TODO: 게임 로직 구현
    }
}