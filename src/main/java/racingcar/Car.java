package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
	private String name;
	private int position;

	public Car(String name) {
		if (name == null || name.isBlank() || name.length() > 20) {
			throw new IllegalArgumentException("Car name must be between 1 and 20 characters.");
		}
		this.name = name;
		this.position = 0;
	}

	public int getPosition() {
		return position;
	}

	public void move(MoveStrategy moveStrategy) {
		if (moveStrategy.canMove()) {
			position++;
		}
	}

	public void moveWithRandom(final int threshold) {
		final int randomNumber = Randoms.pickNumberInRange(0, 9);
		move(new ThresholdMoveStrategy(threshold, randomNumber));
	}

	@Override
	public String toString() {
		final StringBuilder builder = new StringBuilder();
		builder.append(name).append(" : ");
		builder.append("-".repeat(Math.max(0, position)));
		return builder.toString();
	}
}
