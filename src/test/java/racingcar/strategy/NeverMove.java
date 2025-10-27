package racingcar.strategy;

public class NeverMove implements MoveStrategy{
    @Override
    public boolean moveable() {
        return false;
    }
}
