package racingcar;

public class TestGenerator implements NumberGenerator {

    private int directionNumber = 0;

    public void setForward() {
        this.directionNumber = 4;
    }

    public void setStop() {
        this.directionNumber = 0;
    }

    @Override
    public int generate() {
        return directionNumber;
    }
}
