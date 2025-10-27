package racingcar.dto;

public record SetupInput (
    int tryCount,
    RacingCars racingCars
){
    public SetupInput {
        if(tryCount < 1){
            throw new IllegalArgumentException("invalid tryCount");
        }
    }

    public static SetupInput create(int tryCount, RacingCars racingCars){
        return new SetupInput(tryCount, racingCars);
    }
}
