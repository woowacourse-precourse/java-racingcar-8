package racingcar.util;

public class InputTryCountValidator {

    public static int validateTryCount(String input) {
        if(input == null || input.isBlank()){
            throw new IllegalArgumentException("시도 횟수가 비어있습니다.");
        }

        int number;
        try{
            number = Integer.parseInt(input);
        } catch (NumberFormatException e){
            throw new IllegalArgumentException("시도 횟수는 숫자이어야 합니다.");
        }

        if(number <=0){
            throw new IllegalArgumentException("시도 횟수는 1이상의 값이어야 합니다.");
        }

        return number;
    }
}
