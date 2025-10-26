package racingcar.model;

import java.util.Arrays;
import java.util.List;
import racingcar.util.ExceptionMessages;

public class CarNameParser {

    public List<String> parse(String input){

        checkNullInput(input);
        checkEmptyInput(input);
        checkSaparatorIncluded(input);

        List<String> parsedNameList;
        parsedNameList = Arrays.asList(input.split(","));

        return parsedNameList;
    }

    private void checkSaparatorIncluded(String input){
        if(!input.contains(",")){
            throw new IllegalArgumentException(ExceptionMessages.ERROR.get()
                    + ExceptionMessages.INPUT_WITHOUT_DELIMITER.get());
        }
    }

    private void checkEmptyInput(String input){
        if(input.trim().isEmpty()){
            throw new IllegalArgumentException(ExceptionMessages.ERROR.get() + ExceptionMessages.INPUT_EMPTY.get());
        }
    }

    private void checkNullInput(String input){
        if(input==null){
            throw new IllegalArgumentException(ExceptionMessages.ERROR.get() + ExceptionMessages.INPUT_NULL.get());
        }
    }

}
