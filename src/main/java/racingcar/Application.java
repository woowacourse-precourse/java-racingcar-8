package racingcar;

import java.util.List;

import camp.nextstep.edu.missionutils.Console;

public class Application {
	public static void main(String[] args) {

		System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
		final List<String> carNames = List.of(Console.readLine().split(","));

		System.out.println("시도할 회수는 몇 회인가요?");
		final int rounds = Integer.parseInt(Console.readLine());

		RacingGame game = new RacingGame(
			carNames.stream()
				.map(String::trim)
				.map(Car::new)
				.toList()
		);

		game.play(rounds);
		System.out.println(game);

		Console.close();
	}
}
