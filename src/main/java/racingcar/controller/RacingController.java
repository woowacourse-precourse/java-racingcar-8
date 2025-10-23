package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
import racingcar.exception.ErrorMessage;
import racingcar.exception.Validator;

import java.util.NoSuchElementException;

public class RacingController {
    public RacingController(){}

    // Controller의 메인 함수
    public void doRacingGame(){
        printMessage(Message.REQUEST_RACING_CAR_NAME);
        String inputCarName = getValidatedInputMessage();
        printMessage(Message.REQUEST_TRY_NUMBER);
        String inputTryNumber = getValidatedInputMessage();
        Validator.validateTryIsInteger(inputTryNumber);
        printMessage(Message.PRINT_RESULT_START);

        //TODO: 아래의 값을 실제 애플리케이션 결과물로 바꾸기
        printMessage(String.format(Message.PRINT_CAR_RECORD,"pobi","_"));
        printMessage(String.format(Message.PRINT_FINAL_WINNER,"pobi"));

    }
    public void printMessage(String message){
        System.out.println(message);
    }

    public String getInputMessage(){
        String inputMessage = Console.readLine().trim();
        return inputMessage;
    }
    public String getValidatedInputMessage(){
        try{
            String inputMessage=getInputMessage();
            Validator.validateNotEmpty(inputMessage);
            Validator.validateNotStartByComma(inputMessage);
            Validator.validateNotEndByComma(inputMessage);
            return inputMessage;
        } catch(NoSuchElementException e){
            throw new IllegalArgumentException(ErrorMessage.INPUT_NULL_ERROR.getMessage());
        }
    }


}


