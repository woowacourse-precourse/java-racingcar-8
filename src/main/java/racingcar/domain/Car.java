package racingcar.domain;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name){
        checkNameLength(name);
        this.name = name;
    }

    private void checkNameLength(String name){
        if(name == null || name.length() > 5){
            throw new IllegalArgumentException("자동차 이름은 1~5자여야 합니다.");
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void increasePosition(){
        this.position = this.position +1;
    }
}
