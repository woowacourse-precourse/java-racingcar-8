package racingcar;

import java.util.ArrayList;
import java.util.List;

public class RacingController {
    private final InputView inputView;
    private final OutputView outputView;

    private static final String INPUT_CAR_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String INPUT_TRY_COUNT = "시도할 횟수는 몇 회인가요?";

    public RacingController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        String carNamesInput = inputView.readInput(INPUT_CAR_NAMES);
        String tryCountInput = inputView.readInput(INPUT_TRY_COUNT);

        // 시도 횟수 파싱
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
