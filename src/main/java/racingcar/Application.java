package racingcar;

import java.util.*;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        NameParser parser = new NameParser();
        RandomNumber randomNumber = new RandomNumber();
        MoveRule moveRule = new MoveRule();

        // 입력
        String rawNames = inputView.inputNames();
        List<String> names = parser.parseName(rawNames);
        int count = inputView.inputCount();

        // 도메인 준비
        Cars cars = new Cars(names);

        // 컨트롤러 실행
        RaceController controller = new RaceController(cars, randomNumber, moveRule, outputView);
        controller.run(count);



        controller.run(count);
    }
}
