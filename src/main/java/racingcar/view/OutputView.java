package racingcar.view;

import java.util.ArrayList;
import java.util.List;

import racingcar.model.Car;

public class OutputView {
	
	public static void roundResultPrint(List<Car> cars) {
		System.out.println("실행 결과");
		for(Car car: cars) {
			System.out.print(car.getName()+" : ");
			for(int i = 0; i < car.getGo(); i++) {
				System.out.print("-");
			}
			System.out.println();
		}
		System.out.println();
	}
	
	public static void winnerPrint(List<Car> cars) {
		if(cars.size() == 0) { return; }
		
		System.out.print("최종 우승자 : ");
		if(cars.size() == 1) {
			System.out.println(cars.get(0).getName());
			return;
		} 
		
		List<String> winners = new ArrayList<>();
		for(Car car : cars) {
			winners.add(car.getName());
		}
		
		System.out.print(String.join(", ", winners));
	}

}