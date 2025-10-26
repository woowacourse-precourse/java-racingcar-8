package domain;

public class InputValidator {

    public static void validateCarName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("자동차 이름에 공백은 사용하지 못합니다.");
        }
        if(name.length() > 5){
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }

    public static void validateRoundValue(String round){
        if (round == null || round.isBlank()) {
            throw new IllegalArgumentException("시도 횟수를 입력해주세요.");
        }

        // 숫자인지 검사
        if (!round.matches("\\d+")) {
            throw new IllegalArgumentException("시도 횟수는 숫자만 입력 가능합니다.");
        }

        int value = Integer.parseInt(round);
        if (value <= 0) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        }
    }
}
