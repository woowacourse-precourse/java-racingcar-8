package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.NoSuchElementException;

public class Input
{
    private final Validator validator;

    public Input()
    {
        this.validator = new Validator();
    }

    //빈 문자열이 입력 되었는지 확인
    private String readLine()
    {
        try
        {
            return Console.readLine();
        }
        catch (NoSuchElementException e)
        {
            throw new IllegalArgumentException(
                    ErrorMessage.ERROR.getMessage() + ErrorMessage.NOINPUT.getMessage() + e);
        }

    }

    public int Number()
    {
        String input = readLine();
        //숫자인지 아닌지 검증
        return validator.parseNumber(input);
    }

    public String[] UserName()
    {
        String input = readLine();
        String[] result = input.split(",");
        //빈 문자열이 있는지 확인
        validator.hasEmptyString(result);
        //5자 이하인지 검증
        return result;
    }


}
