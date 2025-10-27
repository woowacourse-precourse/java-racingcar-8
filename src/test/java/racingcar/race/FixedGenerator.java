package racingcar.race;


import racingcar.domain.support.NumberGenerator;

public class FixedGenerator implements NumberGenerator {
    private final int fixed;
    public FixedGenerator(int fixed) { this.fixed = fixed; }
    @Override public int nextInt0to9() { return fixed; }
}