package racingcar.view;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Validator
{
    public int parseNumber(String input)
    {
        try
        {
            return Integer.parseInt(input);
        }
        catch(NumberFormatException e)
        {
            throw new IllegalArgumentException(
                    ErrorMessage.ERROR.getMessage() + ErrorMessage.NOTNUMBER.getMessage()+e
            );
        }
    }

    public boolean hasEmptyString(String[] inputs)
    {
        for(String input : inputs)
        {
            EmptyString(input);
        }
        return true;
    }

    private boolean EmptyString(String input)
    {
        if(Objects.equals(input, ""))
        {
            throw new IllegalArgumentException(
                    ErrorMessage.ERROR.getMessage() + ErrorMessage.EMPTYSTRING.getMessage()
            );
        }
        return true;
    }

    public boolean underFive(String[] inputs)
    {
        for(String input : inputs)
        {
            checkUnderFive(input);
        }
        return true;
    }

    private boolean checkUnderFive(String input)
    {
        if(input.length()>5)
        {
            throw new IllegalArgumentException(
                    ErrorMessage.ERROR.getMessage() + ErrorMessage.UNDERFIVE.getMessage()
            );
        }
        return true;
    }

    //숫자가 음수인지 검증
    public boolean isNegative(int input)
    {
        if(input < 0)
        {
            throw new IllegalArgumentException(
                    ErrorMessage.ERROR.getMessage() + ErrorMessage.NEGATIVE.getMessage()
            );
        }
        return true;
    }

    //경주차의 이름이 겹치는지 검증
    public boolean duplicationName(String[] input)
    {
        Set<String> names = new HashSet<>(Arrays.asList(input));
        if(names.size() != input.length)
        {
            throw new IllegalArgumentException(
                    ErrorMessage.ERROR.getMessage() + ErrorMessage.DUPLICATION.getMessage()
            );
        }
        return true;
    }
}
