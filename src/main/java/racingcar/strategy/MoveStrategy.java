package racingcar.strategy;

import java.util.function.IntUnaryOperator;

public interface MoveStrategy {

    boolean support(int random);

    IntUnaryOperator move();


}
