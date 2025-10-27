package racingcar.view;

import java.util.List;

import racingcar.model.Car;

public class OutputView {
	
	public static void roundResultPrint(List<Car> cars) {
		for(Car car: cars) {
			System.out.print(car.getName()+" : ");
			for(int i = 0; i < car.getGo(); i++) {
				System.out.print("-");
			}
			System.out.println();
		}
		System.out.println();
	}
	

}
