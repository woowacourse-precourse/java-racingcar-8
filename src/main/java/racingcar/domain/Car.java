package racingcar.domain;

public class Car {
    
    private final String name;
    private int position;
    
    public Car(String name) {
        this.name = name;
        this.position = 0;
    }
    
    public String getName() {
        return name;
    }
    
    public int getPosition() {
        return position;
    }
    
    public void move() {
        this.position++;
    }
    
    public void stay() {
        // 정지 시에는 아무것도 하지 않음
    }
}
