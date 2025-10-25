package racingcar.domain.car;

public class NameRule {
    private final int maxLength;

    private NameRule(int maxLength) {
        this.maxLength = maxLength;
    }

    public static NameRule ofDefault() {
        NameRule nameRule = new NameRule(5);

        return nameRule;
    }

    public static NameRule of(int maxLength) {
        NameRule nameRule = new NameRule(maxLength);

        return nameRule;
    }

    public void validate(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 빈값일 수 없습니다.");
        }
        if (name.length() > maxLength) {
            throw new IllegalArgumentException("자동차 이름은 최대 " + maxLength + "자여야 합니다.");
        }
    }
}
