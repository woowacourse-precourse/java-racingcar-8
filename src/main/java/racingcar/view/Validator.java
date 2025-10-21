package racingcar.view;

import java.util.Objects;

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
}
