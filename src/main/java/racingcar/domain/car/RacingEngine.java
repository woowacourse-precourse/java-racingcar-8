package racingcar.domain.car;

public class RacingEngine implements Engine {

    private static final int FORWARD_MINIMUM_FUEL = 4;

    private final FuelGenerator fuelGenerator;
    private int fuel;

    private RacingEngine(FuelGenerator fuelGenerator) {
        this.fuelGenerator = fuelGenerator;
    }

    public static RacingEngine from(FuelGenerator fuelGenerator) {
        return new RacingEngine(fuelGenerator);
    }

    @Override
    public void refuel() {
        fuel = fuelGenerator.generateFuel();
    }

    @Override
    public boolean canRun() {
        return fuel >= FORWARD_MINIMUM_FUEL;
    }

}
