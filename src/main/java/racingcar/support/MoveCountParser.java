package racingcar.support;

/*
* 사용자가 입력한 이동 횟수를 검증하고 정수로 변환하는 클래스
* - 공백, 음수, 숫자 형식 오류 등 처리
* */
public class MoveCountParser {

    public int parse(String input) {
        if(input == null) {
            throw new IllegalArgumentException("이동 횟수를 입력해주세요.");
        }

        String trimmed = input.trim();
        if(trimmed.isEmpty()) {
            throw new IllegalArgumentException("이동 횟수를 입력해주세요.");
        }

        int value;
        try {
            value = Integer.parseInt(trimmed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("이동 횟수는 숫자만 입력 가능합니다.");
        }

        if (value <= 0) {
            throw new IllegalArgumentException("이동 횟수는 1 이상의 정수여야 합니다.");
        }

        return value;
    }
}
