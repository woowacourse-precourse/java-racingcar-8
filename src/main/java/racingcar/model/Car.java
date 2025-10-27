package racingcar.model;


public class Car {
    private final String name;
    private int score;

    public Car(Builder builder) {
        this.name = builder.name;
        this.score = builder.score;
    }

    public static class Builder {
        private String name;
        private int score;

        public Builder name(String name) {
            this.name = name;
            this.score = 0;
            return this;
        }

        public Builder score(int score) {
            this.score = score;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void move() {
        score++;
    }
}
