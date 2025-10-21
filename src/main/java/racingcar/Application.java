package racingcar;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class Application {
    static final String PROMPT_CAR_NAMES = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    static final String PROMPT_TRY_COUNT = "시도할 횟수는 몇 회인가요?";

    public static void main(String[] args) {
        //1. 입력받기
        System.out.println(PROMPT_CAR_NAMES);
        String input = Console.readLine();
        System.out.println(PROMPT_TRY_COUNT);
        int tryCnt = Integer.parseInt(Console.readLine());

        //2.Input 문자열 포멧
        InputView inputView = new InputView();
        List<String> carNames = inputView.readCarNames(input);

        //3.검증하기
        Validator validator = new Validator();
        validator.validateCarNames(carNames);

        //4.List<Car> 만들기 및 추가
        List<Car> carList = new ArrayList<>();
        for (String name : carNames) {
            carList.add(new Car(name));
        }

        //5.레이싱 시작
        ResultFormatter resultFormatter = new ResultFormatter();
        while (tryCnt -- > 0){
            //1. 각 Car 객체 마다 run 을 실행
            StringBuilder sb = new StringBuilder();
            for (Car car : carList) {
                int randomNumber = Randoms.pickNumberInRange(0,9);
                car.run(randomNumber);
                sb.append(resultFormatter.currentState(car)).append("\n");
            }
            System.out.println(sb.toString());
        }
        System.out.println(resultFormatter.getFinalWinner(carList));
    }
}
