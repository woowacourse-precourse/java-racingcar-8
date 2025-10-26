package racingcar;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RacingGame {
	private final List<Car> cars;
	private static final int threshold = 4;

	public RacingGame(List<Car> cars) {
		this.cars = new ArrayList<>(cars);
	}

	public void play(int rounds) {
		System.out.println("실행 결과");
		for (int i = 0; i < rounds; i++) {
			playOneRound();
			System.out.println();
		}
	}

	private void playOneRound() {
		for (Car car : cars) {
			car.moveWithRandom(threshold);
			System.out.println(car);
		}
	}

	private List<Car> getWinners() {
		final int maxPosition = cars.stream()
			.mapToInt(Car::getPosition)
			.max()
			.orElse(0);

		return cars.stream()
			.filter(car -> car.getPosition() == maxPosition)
			.collect(Collectors.toList());
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();

		builder.append("최종 우승자 : ");

		final List<Car> winners = getWinners();
		for (int i = 0; i < winners.size(); i++) {
			builder.append(winners.get(i).getName());
			if (i < winners.size() - 1) {
				builder.append(", ");
			}
		}

		return builder.toString();
	}
}
