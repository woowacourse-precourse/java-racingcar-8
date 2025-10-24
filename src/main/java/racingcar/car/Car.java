package racingcar.car;

public class Car {
    private final String name;
    private CarState state;
    private int forwardCount;

    public Car(String name) {
        this.name = name;
        this.state = CarState.STOP;
    }

    public String getName() {
        return name;
    }

    public void forward(int n) {
        this.state = CarState.FORWOARD;
        this.forwardCount = n;
    }

    public void stop() {
        this.state = CarState.STOP;
    }

    public void printLastRace(int n) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.name);
        sb.append(" : ");
        for(int i = 0; i < n; ++i) {
            sb.append("-");
        }
        System.out.println(sb.toString());
    }
}
