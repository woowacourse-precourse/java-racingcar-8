package racingcar;

public class Car {

    private String name;
    private int point = 0;
    private int total = 0;

    public Car(String name) {
        this.name = name;

    }

    public String getName() {
        return name;
    }

    public int getPoint() {
        return point;
    }

    public void setPoint(int point) {
        this.point = point;
    }

    public void increasePoint(){
        point++;
    }
}
