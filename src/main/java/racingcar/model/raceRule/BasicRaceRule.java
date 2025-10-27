package racingcar.model.raceRule;

public class BasicRaceRule implements RaceRule {

    @Override
    public boolean isMove(int number) {
        return number > 3;
    }
}
