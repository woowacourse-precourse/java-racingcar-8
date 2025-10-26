package racingcar.util;

public class ValidatorUtils {
    public static void validateNameLength(String name){
        if(name.length() > 5){
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
    }

    public static void validateTotalRounds(String totalRounds){
        try {
            int rounds = Integer.parseInt(totalRounds);
            if(rounds <= 0){
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
        } catch (NumberFormatException e){
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}
