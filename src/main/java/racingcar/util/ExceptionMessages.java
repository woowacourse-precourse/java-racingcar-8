package racingcar.util;

public enum ExceptionMessages {

    ERROR("[ERROR] : "),
    INPUT_EMPTY("빈 문자열이 입력되었습니다."),
    INPUT_NULL("null값이 입력되었습니다."),
    INPUT_WITHOUT_DELIMITER("구분자(,)로 이름을 구분해 입력해주세요."),
    ;

    private final String message;

    ExceptionMessages(String message){
        this.message = message;
    }

    public String get(){
        return message;
    }
}
