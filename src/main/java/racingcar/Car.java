package racingcar;

public class Car {
    private final String name;
    private int position;

    public Car(String name){
        this.name = name;
        this.position = 0;
    }

    // getter
    public String getName() {
        return name;
    }

    public int getPosition(){
        return position;
    }

    // setter
    public void move(){
        this.position++;
    }

}
