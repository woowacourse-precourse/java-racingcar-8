package racingcar.validator;

public class RoundValidate {

private static final int MIN_ROUND_NUMBER = 1;

    public static void validatePositiveRound(int round){
        if(round < MIN_ROUND_NUMBER){
            throw new IllegalArgumentException("시도 횟수는 "+MIN_ROUND_NUMBER+ " 이상이어야 합니다");
        }
    }
}
