package racingcar;

public class Car {
    private String name;
    private int position;

    public Car(String name){
        this.name = name;
        position = 0;
    }

    public void move(int moving){
        if (moving >=4){
            position++;
        }
    }

    public String getName(){
        return name;
    }

    public int getPosition(){
        return position;
    }

    public String getPositionString(){
        return ("-").repeat(position);
    }
}
