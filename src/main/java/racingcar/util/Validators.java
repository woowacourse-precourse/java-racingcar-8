package racingcar.util;

import static racingcar.util.ErrorMessage.*;

public final class Validators {
    private static final int NAME_MIN = 1;
    private static final int NAME_MAX = 5;

    private Validators() { }

    // 자동차 이름 길이 검사하는 메서드
    static void validateNameLength(String name) {
        if (name == null) {
            throw new IllegalArgumentException(NAME_NULL);
        }

        // 앞 뒤 공백 허용 → trim 함수 사용
        String n = name.trim();
        if ( n.length() < NAME_MIN || n.length() > NAME_MAX){
            throw new IllegalArgumentException(NAME_LENGTH);
        }
    }

    // 빈 이름 유무 검사하는 메서드 ex) pobi,,jun / pobi, ,jun
    static void validateNoEmptyToken(String token) {
        if (token == null || token.trim().isEmpty()){
            throw new IllegalArgumentException(NAME_EMPTY);
        }
    }

    // 쉼표 외 다른 구분자 썼는지 검사하는 메서드
    static void validateNoForeignSeparatorsWhenNoComma(String raw){
        if (raw == null) {
            throw new IllegalArgumentException(INPUT_REQUIRED);
        }
        String s = raw.trim();
        if (s.indexOf(',') >= 0) {
            return; // 쉼표가 있으면 통과
        }
        if (s.contains("|") || s.contains(";") || s.contains("/") || s.contains("\\") || s.contains(":")) {
            throw new IllegalArgumentException(NAME_SEPARATOR);
        }
    }




}
