package racingcar;


public class Car {
    String name; //자동차 이름
    int distance;
    String footPrint;

    Car(String name) {
        this.name = name;
        distance = 0;
        footPrint = "";
    }

    public void move() {
        this.distance += 1;
        footPrint += "-";
    }

    public boolean isMove(int random) {
        return random >= 4;
    }

    public String race(int random) {
        if (isMove(random)) {
            move();
        }
        return toString();
    }

    @Override
    public String toString() {
        return this.name + " : " + this.footPrint;
    }
}
