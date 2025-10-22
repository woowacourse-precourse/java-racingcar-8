package racingcar.view;

public enum ErrorMessage
{
    ERROR("[ERROR]"),
    NOINPUT("입력을 받지 못했습니다."),
    EMPTYSTRING("이름이 빈 문자열 일 수 없습니다."),
    NEGATIVE("입력이 음수 입니다."),
    DUPLICATION("경주차의 이름이 중복되었습니다."),
    UNDERFIVE("이름은 다섯 글자 이하여야 합니다."),
    NOTNUMBER("숫자가 아닙니다.");

    private final String message;

    ErrorMessage(String message)
    {
        this.message = message;
    }

    public String getMessage()
    {
        return message;
    }
}