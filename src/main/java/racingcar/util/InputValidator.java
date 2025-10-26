package racingcar.util;

public class InputValidator {

    public static void validateCarNameInput(String input){
        if(input == null || input.isBlank()){
            throw new IllegalArgumentException("자동차 이름 입력이 비어있습니다.");
        }
    }

    public static void validateCarNameToken(String token){
        if(token == null || token.isBlank()){
            throw new IllegalArgumentException("비어있는 자동차 이름이 존재합니다.");
        }
        if(token.length() < 1 || token.length() > 5){
            throw new IllegalArgumentException("자동차 이름은 1~5자이어야 합니다.");
        }
    }
}
