package racingcar.service;

public class InputTimesVerification {
    public static void inputTimesAllVerification(String times){
        notInputTimesValidate(times);
        inputTimesValidate(times);
        inputTimesZeroValidate(times);
        notInputTimesBlankValidate(times);
    }
    // 횟수 입력 시 양수인 정수가 아닌 문자, 음수, 0, 공백이 들어갔을 때
    private static void inputTimesValidate(String times) {
        for (char c : times.toCharArray()) {
            if (!Character.isDigit(c)) {
                throw new IllegalArgumentException("올바르지 않은 문자입니다.");
            }
        }
    }
    // 횟수를 입력하지 않았을 때
    private static void notInputTimesValidate(String times) {
        if (times.isEmpty()) {
            throw new IllegalArgumentException("횟수를 입력하지 않았습니다.");
        }
    }

    private static void inputTimesZeroValidate(String times) {
        if (times.trim().startsWith("0")){
            throw new IllegalArgumentException("횟수는 0으로 시작할 수 없습니다.");
        }
    }

    private  static void notInputTimesBlankValidate(String times) {
        if (times.isBlank()){
            throw new IllegalArgumentException("횟수를 공백으로 둘 수 없습니다");
        }
        if (times.contains(" ")){
            throw new IllegalArgumentException("횟수에 공백이 들어갈 수 없습니다");
        }
        if (times.matches(".*\\\\s+.*")){
            throw new IllegalArgumentException("횟수에 공백문자는 들어갈 수 없습니다.");
        }
    }
}
