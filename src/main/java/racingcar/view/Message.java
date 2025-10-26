package racingcar.view;

public enum Message
{
    COLON(" : "),
    HYPHEN("-"),
    WINNER("최종 우승자"),
    INIT("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)"),
    FREQUNENCY("시도할 횟수는 몇 회인가요?"),
    RUNRESULT("실행결과");

    private final String message;

    Message(String message)
    {
        this.message = message;
    }

    public String getMessage()
    {
        return message;
    }
}