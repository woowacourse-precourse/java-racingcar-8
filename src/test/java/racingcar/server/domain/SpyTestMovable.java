package racingcar.server.domain;

class SpyTestMovable implements Movable {
    private Position position;

    public SpyTestMovable() {
        this(new Position(0));
    }

    public SpyTestMovable(Position position) {
        this.position = position;
    }

    @Override
    public Position getPosition() {
        return position;
    }
}