package racingcar;

public class ThresholdMoveStrategy implements MoveStrategy {
	private final int threshold;
	private final int randomNumber;

	public ThresholdMoveStrategy(int threshold, int randomNumber) {
		this.threshold = threshold;
		this.randomNumber = randomNumber;
	}

	@Override
	public boolean canMove() {
		return randomNumber >= threshold;
	}
}
