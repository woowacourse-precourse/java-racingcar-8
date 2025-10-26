package racingcar.domain;

public class Car {

    private Integer now;
    private final String name;

    public Car(String name, int now) {
        this.name = name;
        this.now = now;
    }

    public Integer getNow() {
        return now;
    }

    public void goOrStop(Integer randomNum) {
        if (randomNum >= 4) {
            now++;
        }
    }

    public void printNow() {
        System.out.print(name + " : ");
        for (int i = 0; i < now; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    public int compareNow(Integer maxMove) {
        return now.compareTo(maxMove);
    }

    public String getName() {
        return name;
    }
}
