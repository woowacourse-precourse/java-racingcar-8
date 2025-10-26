package racingcar;

public class Validation {
    public static void validate(String[] carNames){
        int i=0 ;
        while (i < carNames.length) {
            if (carNames[i].length() > 5) {
                throw new IllegalArgumentException("경주할 자동차 이름은 5자 이하만 가능합니다.");
            }
            i++;
        }
    }
}

