package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Car;
import racingcar.exception.ErrorMessage;
import racingcar.exception.Validator;

import java.util.List;
import java.util.Map;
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

    public void printResult(List<Map<String, Integer>> gameHistory, String finalWinner){
        printMessage(Message.PRINT_RESULT_START);
        for (Map<String, Integer> history : gameHistory){
            printOneRoundCarPosition(history);
        }
        printMessage("");
        printMessage(String.format(Message.PRINT_FINAL_WINNER,finalWinner));
    }

    public void printOneRoundCarPosition(Map<String, Integer> history){
        for (String key : history.keySet()){
            printMessage(String.format(Message.PRINT_CAR_RECORD, key, "-".repeat(history.get(key))));
        }
        printMessage("");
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
            String inputMessage = getInputMessage();
            Validator.validateNotEmpty(inputMessage);
            return inputMessage;
        } catch(NoSuchElementException e){
            throw new IllegalArgumentException(ErrorMessage.INPUT_NULL_ERROR.getMessage());
        }
    }


}
