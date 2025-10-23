package racingcar.ioprocessor;

import camp.nextstep.edu.missionutils.Console;

public class ConsoleInputHandler implements InputHandler{
    @Override
    public String read(String message){
        System.out.println(message);
        return Console.readLine();
    }
}
