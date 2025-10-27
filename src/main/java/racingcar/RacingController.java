package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        String carNamesInput = inputView.readCarNames();
        // 자동차 이름 유효성 검사
        InputValidator.validateCarName(carNamesInput);

        String tryCountInput = inputView.readTryCount();
        // 시도 횟수 유효성 검사 후 정수 변환
        InputValidator.validateTryCount(tryCountInput);
        int tryCount = Integer.parseInt(tryCountInput);

        // Car 리스트 생성
        List<Car> cars = createCarsFromInput(carNamesInput);

        // Service 생성
        RacingService racingService = new RacingService(cars);

        // 시도 횟수만큼 라운드 실행 후 결과 출력
        for (int i = 0; i < tryCount; i++) {
            racingService.runRound();
            outputView.printRoundResult(racingService.getCars());
        }

        // 우승자 출력
        List<Car> championCars = racingService.getChampionCars();
        outputView.printChampion(championCars);
    }

    private List<Car> createCarsFromInput(String carNamesInput) {
        String[] carNames = carNamesInput.split(",");
        List<Car> cars = new ArrayList<Car>();
        for (String carName : carNames) {
            cars.add(new Car(carName.trim()));
        }
        return cars;
    }
}
