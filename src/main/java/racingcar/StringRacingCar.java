package racingcar;

import java.util.List;

public class StringRacingCar {
    public List<String> runRace(String inputNames, String inputTryCount) {
        List<String> names = new ValidateNames().parse(inputNames);
        int tryCount = new ValidateTryCount().parse(inputTryCount);

        Cars cars = new Cars(names);

        // RacePrinter 클래스 객체를 메모리에 새로 만듬. 실행x
        RacePrinter printer = new RacePrinter();
        System.out.println("실행 결과");
        // 시도 횟수만큼 반복
        for (int i = 0; i < tryCount; i++) {
            cars.raceOnce();
            printer.printRound(cars.getCars());
        }

        return cars.getWinners();
    }
}

// Cars 클래스는 car를 여러개를 한번에 관리하는게 목적이다.
// Car는 자동차 한대 Cars는 자동차 여러 대

// 그럼 Cars 내분에 자동차들을 List로 보관해야 한다. 여러대니까
// private final List<Car> cars;
// 바로 Car의 객체들이다.

// public Cars(List<String> names) {
// List<Car> temp = new ArrayList<>();
// for (String n : names) {
// temp.add(new Car(n));
// }
// this.cars = temp;
// }

// Cars 객체를 만들때 list로 ["pobi", "woni", "jun"] 이런식으로 전달 받는다.
// temp라는 임시 저장 공간이 있고 여기에 names를 하나씩 [Car("pobi"), Car("woni"), Car("jun")].
// temp.add(new Car(n)); 여기서 각 이름당 하나의 Car 라는 생성자를 호출한다.
// 완선된 자동차 리스트를 Cars 라는 객체의 멤버 변수로 cars에 저장한다.
// temp -> [Car("pobi"), Car("woni"), Car("jun")]

// 이러면 최종 적으로 Cars 라는 객체 내부에 자동차 세 대가 들어 있는 리스트가 가지게 된다.