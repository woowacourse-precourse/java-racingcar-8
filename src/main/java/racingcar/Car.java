package racingcar;


public class Car {

    public String name;
    public int state = 0;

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

    public String getName() {
        return this.name;
    }
}
