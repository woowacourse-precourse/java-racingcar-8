package racingcar;

/**
 * 자동차 경주 게임의 설정값들을 관리하는 불변 객체
 */
public record GameConfig(
        int maxNameLength,
        int moveThreshold,
        int randomMin,
        int randomMax
) {
    public static final GameConfig DEFAULT = new GameConfig(5, 4, 0, 9);
    
    public GameConfig {
        // Compact constructor로 검증 로직
        if (maxNameLength <= 0) {
            throw new IllegalArgumentException("최대 이름 길이는 양수여야 합니다.");
        }
        if (moveThreshold < 0 || moveThreshold > randomMax) {
            throw new IllegalArgumentException("이동 임계값은 0 이상 최대 랜덤값 이하여야 합니다.");
        }
        if (randomMin >= randomMax) {
            throw new IllegalArgumentException("최소값은 최대값보다 작아야 합니다.");
        }
    }
}