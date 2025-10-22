package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final GameConfig config = GameConfig.DEFAULT;
    
    private final String name;
    private int position;
    
    public Car(String name) {
        validateName(name);
        this.name = name;
        this.position = 0;
    }
    
    private void validateName(String name) {
        // 자동차 이름은 null, 공백, 5자 초과 불가
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        if (name.length() > config.maxNameLength()) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }
    }
    
    public void move() {
        // 0~9 랜덤값 중 4 이상이면 전진하는 게임 규칙
        int randomValue = Randoms.pickNumberInRange(config.randomMin(), config.randomMax());
        if (randomValue >= config.moveThreshold()) {
            position++;
        }
    }
    
    public String getName() {
        return name;
    }
    
    public int getPosition() {
        return position;
    }
    
    public String getPositionDisplay() {
        return "-".repeat(position);
    }
}