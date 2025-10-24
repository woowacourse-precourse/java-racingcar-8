package racingcar;

public class Car {
    // 자동차 한대의 상태
    // move() getPosition(), getName()

    private final String name;
    private int position = 0;

    public Car(String name){
        validateName(name);
        this.name = name;
    }

    private void validateName(String name){
        if (name == null || name.isEmpty()){
            throw new IllegalArgumentException("자동차 이름이 비어있습니다.");
        }
        if (name.length() > 5){
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다. " + name);
        }
    }

    public void move(int randomNumber){
        if (randomNumber >= 4){
            position ++;
        }
    }

    public String getName(){
        return name;
    }

    public int getPosition(){
        return position;
    }

}
