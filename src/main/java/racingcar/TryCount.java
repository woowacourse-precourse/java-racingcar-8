package racingcar;

public class TryCount {
    public static int parse(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수 입력이 null 입니다.");
        }
        String s = raw.trim();
        if (s.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수를 입력하세요.");
        }
        if (!isAllDigits(s)) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 양의 정수여야 합니다: " + s);
        }
        int n = Integer.parseInt(s);
        if (n <= 0) {
            throw new IllegalArgumentException("[ERROR] 시도 횟수는 1 이상이어야 합니다: " + n);
        }
        return n;
    }

    private static boolean isAllDigits(String s) {
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch < '0' || ch > '9') {
                return false;
            }
        }
        return true;
    }
}