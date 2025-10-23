package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.exception.ErrorMessage;
import racingcar.exception.Validator;

import java.util.NoSuchElementException;

public class View {

    public String requestCarName(){
        printMessage(Message.REQUEST_RACING_CAR_NAME);
        String inputCarName = getNotNullInputMessage();
        Validator.validateNotStartByComma(inputCarName);
        Validator.validateNotEndByComma(inputCarName);
        return inputCarName;
    }

    public Integer requestTryNumber(){
        printMessage(Message.REQUEST_TRY_NUMBER);
        String inputTryNumber = getNotNullInputMessage();
        Validator.validateIsInteger(inputTryNumber);
        return Integer.parseInt(inputTryNumber);
    }

    public void printResult(String gameHistory,String finalWinner){
        printMessage(Message.PRINT_RESULT_START);
        printMessage(gameHistory);
        printMessage(String.format(Message.PRINT_FINAL_WINNER,finalWinner));
    }


    public void printMessage(String message){
        System.out.println(message);
    }

    public String getInputMessage(){
        String inputMessage = Console.readLine().trim();
        return inputMessage;
    }

    public String getNotNullInputMessage(){
        try{
            String inputMessage=getInputMessage();
            Validator.validateNotEmpty(inputMessage);
            return inputMessage;
        } catch(NoSuchElementException e){
            throw new IllegalArgumentException(ErrorMessage.INPUT_NULL_ERROR.getMessage());
        }
    }


}
