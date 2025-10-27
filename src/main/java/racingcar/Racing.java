package racingcar;

public class Racing {

    private final Cars cars;
    private final int tryCount;

    private Racing(Cars cars, int tryCount){
        this.cars = cars;
        this.tryCount = tryCount;
    }

    // 정적 팩토리 메소드
    public static Racing getInstance(Cars cars, int tryCount){
        Input.validationTry(tryCount);
        return new Racing(cars, tryCount);
    }

    public void start(){
        System.out.println("\n실행 결과");

        for (int i = 0; i < tryCount; i++) {
            cars.move(new RandomStrategy());
            Output.printMoveResult(cars);
        }
    }

}
