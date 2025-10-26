package racingcar.server.domain;

public interface Movable {
    default void move(int position){
        if(isMovable(position))
            getPosition().setValue(getPosition().getValue() + 1);
    }
    default boolean isMovable(int position){
        return position>=4;
    }
    Position getPosition();
}
