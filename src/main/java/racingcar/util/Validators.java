package racingcar.util;

public final class Validators {
    private static final int NAME_MIN = 1;
    private static final int NAME_MAX = 5;

    private Validators() { }

    // 자동차 이름 길이 검사하는 메서드
    static void validateNameLength(String name) {
        if (name == null) {
            throw new IllegalArgumentException("입력이 Null입니다.");
        }

        // 앞 뒤 공백 허용 → trim 함수 사용
        String n = name.trim();
        if ( n.length() < NAME_MIN || n.length() > NAME_MAX){
            throw new IllegalArgumentException("자동차 이름은 1~5자여야 합니다.");
        }
    }

    // 빈 이름 유무 검사하는 메서드 ex) pobi,,jun / pobi, ,jun
    static void validateNoEmptyToken(String token) {
        if (token == null || token.trim().isEmpty()){
            throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
        }
    }

    // 쉼표 외 다른 구분자 썼는지 검사하는 메서드
    static void validateNoForeignSeparatorsWhenNoComma(String raw){
        if (raw == null) {
            throw new IllegalArgumentException("입력이 null입니다.");
        }
        String s = raw.trim();
        if (s.indexOf(',') >= 0) {
            return; // 쉼표가 있으면 통과
        }
        if (s.contains("|") || s.contains(";") || s.contains("/") || s.contains("\\") || s.contains(":")) {
            throw new IllegalArgumentException("쉼표(,) 외 구분자는 사용할 수 없습니다.");
        }
    }




}
