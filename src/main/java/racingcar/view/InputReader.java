package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import static racingcar.message.ErrorMessage.NUMBER_FORMAT_ERROR;

public class InputReader {

    public int getTryNumber() {
        try{
            return Integer.parseInt(Console.readLine());
        }catch (NumberFormatException e){
            throw new IllegalArgumentException(NUMBER_FORMAT_ERROR.getMessage());
        }
    }

    public String getCarNames() {
        return Console.readLine().trim();
    }

}
