package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class Input
{
    public String readLine()
    {
        return Console.readLine();
    }

    public int readNumber()
    {
        String input = Console.readLine();
        return Integer.parseInt(input);
    }


}
