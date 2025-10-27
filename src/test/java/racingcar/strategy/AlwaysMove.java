package racingcar.strategy;


public class AlwaysMove implements MoveStrategy {

    @Override
    public boolean moveable() {
        return true;
    }



}
