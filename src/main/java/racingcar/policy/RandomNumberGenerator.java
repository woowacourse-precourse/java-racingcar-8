package racingcar.policy;

public final class RandomNumberGenerator implements NumberGenerator {
    @Override public int next() { return (int)(Math.random() * 10);}
}
