package racingcar.racinggame.generator;


import camp.nextstep.edu.missionutils.Randoms;

public class RandomValueGenerator implements ValueGenerator{

    private final int start;
    private final int end;

    public RandomValueGenerator(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public long generate() {
        return Randoms.pickNumberInRange(start, end);
    }
}
