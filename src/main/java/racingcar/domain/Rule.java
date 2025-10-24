package racingcar.domain;

@FunctionalInterface
public interface Rule {
    boolean isSatisfiedBy(int randomNumber);
}
