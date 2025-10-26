package racingcar;

public class Validation {
    public static void validateCarNames(String[] carNames){
        int i=0 ;
        while (i < carNames.length) {
            if (carNames[i].length() > 5) {
                throw new IllegalArgumentException("경주할 자동차 이름은 5자 이하만 가능합니다.");
            }
            i++;
        }
    }

    public static void validateNoAttempts(int nAttempts) {

        if (nAttempts == 0) {
            throw new IllegalArgumentException("시도할 횟수는 0이 될 수 없음");
        }
    }
}

