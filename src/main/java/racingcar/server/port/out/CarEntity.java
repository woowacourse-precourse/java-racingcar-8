package racingcar.server.port.out;


public class CarEntity implements CarDao{
    private String name;
    private int goCount;
    public CarEntity(String name) {
        this(name,0);
    }

    public CarEntity(String name, int goCount) {
        this.name = name;
        this.goCount = goCount;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getPosition() {
        return goCount;
    }
}
