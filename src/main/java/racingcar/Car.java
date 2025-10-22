package racingcar;


public class Car {

    public String name;
    public int state = 5;

    public void move() {
        this.state++;
    }

    public void setName(String name) {
        if (name.length() <= 5) {
            this.name = name;
        } else {
            System.out.println("잘못된값");
        }
    }

    public int getState() {
        return this.state;
    }
}
