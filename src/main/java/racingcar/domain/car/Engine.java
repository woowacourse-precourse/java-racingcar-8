package racingcar.domain.car;

public class Engine {

    private static final int MINIMUM_FUEL = 4;

    private final FuelGenerator fuelGenerator;
    private int fuel;

    private Engine(FuelGenerator fuelGenerator) {
        this.fuelGenerator = fuelGenerator;
    }

    public static Engine from(FuelGenerator fuelGenerator) {
        return new Engine(fuelGenerator);
    }

    public void refuel() {
        fuel = fuelGenerator.generateFuel();
    }

    public boolean canRun() {
        return fuel >= MINIMUM_FUEL;
    }

}
