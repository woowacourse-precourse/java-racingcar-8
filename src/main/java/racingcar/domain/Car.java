package racingcar.domain;

public class Car {

    private final String name;
    private String progress = "";

    public Car(String name) {
        this.name = name;
    }

    public void move(int randomNumber) {
        if (randomNumber >= 4) {
            progress += "-";
        }
    }

    public String getName() {
        return name;
    }

    public String getProgress() {
        return progress;
    }

    public int getScore() {
        return progress.length();
    }
}
