package racingcar;

public class Car {
    private String name;
    private Integer roundCount;
    private Integer movedDistance;

    public Car(String name, Integer roundCount, Integer movedDistance) {
        this.name = name;
        this.roundCount = roundCount;
        this.movedDistance = movedDistance;
    }

    public void printCarStatus() {
        System.out.println(this.name + " : " + "-".repeat(this.movedDistance));
    }
}
