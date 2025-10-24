package racingcar.racinggame;

import racingcar.racinggame.predicate.MovePredicate;

public class RacingCar{

    private long position;

    public RacingCar(long position) {
        this.position = position;
    }

    public void move(MovePredicate movePredicate) {
        if(movePredicate.canMove()) {
            position++;
        }
    }

    public long getPosition() {
        return this.position;
    }

    public RacingCar copy(){
        return new RacingCar(this.position);
    }
}
