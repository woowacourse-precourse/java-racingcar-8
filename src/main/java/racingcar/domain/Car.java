package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int MOVING_THRESHOLD = 4;
    private static final int MIN_RANDOM_VALUE = 0;
    private static final int MAX_RANDOM_VALUE = 9;
    
    private final CarName name;
    private int position;
    
    public Car(CarName name) {
        this.name = name;
        this.position = 0;
    }
    
    public Car(CarName name, int position) {
        this.name = name;
        this.position = position;
    }
    
    public void move() {
        int randomValue = Randoms.pickNumberInRange(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
        if (randomValue >= MOVING_THRESHOLD) {
            position++;
        }
    }
    
    public CarName getName() {
        return name;
    }
    
    public int getPosition() {
        return position;
    }
    
    public boolean isAtPosition(int targetPosition) {
        return position == targetPosition;
    }
    
    public String getPositionString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < position; i++) {
            sb.append("-");
        }
        return sb.toString();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Car car = (Car) obj;
        return position == car.position && name.equals(car.name);
    }
    
    @Override
    public int hashCode() {
        return name.hashCode() + position;
    }
    
    @Override
    public String toString() {
        return name.getName() + " : " + getPositionString();
    }
}
