package racingcar.model;

import racingcar.util.Config;
import racingcar.util.ExceptionMessages;

public class RaceNumber {

    private final int raceNumber;

    public RaceNumber(String input) {
        checkNullInput(input);
        checkEmptyInput(input);
        int parsedNumber = parseNumber(input);
        checkNumericRange(parsedNumber);
        this.raceNumber = parsedNumber;
    }

    private void checkEmptyInput(String input){
        if(input.trim().isEmpty()){
            throw new IllegalArgumentException(ExceptionMessages.INPUT_EMPTY.get());
        }
    }

    private void checkNullInput(String input){
        if(input==null){
            throw new IllegalArgumentException(ExceptionMessages.INPUT_NULL.get());
        }
    }

    private int parseNumber(String input){
        try{
            int parsedNumber = Integer.parseInt(input);
            return parsedNumber;
        }catch (NumberFormatException e){
            throw new IllegalArgumentException(ExceptionMessages.RACE_NUMBER_WRONG_FORMAT.get());
        }
    }

    public int getRaceNumber() {
        return raceNumber;
    }

    private void checkNumericRange(int input){
        if(input < Config.MINIMUM_RACE_NUMBER.get()){
            throw new IllegalArgumentException(ExceptionMessages.RACE_NUMBER_UNDER_MINIMUM.get());
        }
    }

}
