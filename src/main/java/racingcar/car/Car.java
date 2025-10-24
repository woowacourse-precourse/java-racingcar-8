package racingcar.car;

public class Car {
    private final String name;
    private int forwardCount;

    public Car(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void forward(int n) {
        this.forwardCount = n;
    }

    public int getForwardCount() {
        return forwardCount;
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
