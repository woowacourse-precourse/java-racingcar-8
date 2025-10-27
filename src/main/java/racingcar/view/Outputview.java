package racingcar.view;

public class Outputview {
    private static final String MSG_CAR_NAME_INPUT_GUIDE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String MSG_ATTEMPT_COUNT_PROMPT = "시도할 횟수는 몇 회인가요?";
    private static final String MSG_EXECUTION_RESULT_HEADER = "실행 결과";
    private static final String MSG_WINNER_PREFIX = "최종 우승자 : ";

    public void printCarNameInputGuide(){
        System.out.println(MSG_CAR_NAME_INPUT_GUIDE);
    }

    public void printAttemptCountPrompt(){
        System.out.println(MSG_ATTEMPT_COUNT_PROMPT);
    }

    public void printExecutionResultHeader(){
        System.out.println(MSG_EXECUTION_RESULT_HEADER);
    }

    public void printLine(String line){
        System.out.println(line);
    }

    public void printEmptyLine(){
        System.out.println("");
    }

    public void printWinners(String winnersNames){
        System.out.println(MSG_WINNER_PREFIX + winnersNames);
    }
}
