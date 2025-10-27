package racingcar.Model;

public class TrialNumber {

    private String numberOfTrials;

    public TrialNumber(String numberOfTrials){
        this.numberOfTrials = numberOfTrials;
        doExceptionHandling(numberOfTrials);
    }

    public int getNumberOfTrials(){
        return stringToInt(numberOfTrials);
    }

    private void doExceptionHandling(String numberOfTrials){
        isNumber(numberOfTrials);
    }

    private void isNumber(String numberOfTrials){
        if (!numberOfTrials.matches("\\d+") || numberOfTrials.charAt(0) == '0'){
            throw new IllegalArgumentException("시도할 횟수에 0이 아닌 숫자만 입력하세요.");
        }
    }

    private int stringToInt(String input){
        return Integer.parseInt(input);
    }



}
