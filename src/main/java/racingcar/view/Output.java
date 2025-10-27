package racingcar.view;

import racingcar.domain.Car;

import java.util.List;

public class Output {
    public static final String NAME_INPUT_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    public static final String ROUND_NUMBER_INPUT_MESSAGE = "시도할 회수는 몇회인가요?";
    public static final String START_ROUND_MESSAGE = "\n실행 결과";
    public static final String WINNER_MESSAGE_START = "최종 우승자 : ";

    public void printRoundResult(List<Car> cars){
        cars.forEach(car -> {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(car.getCarName());
            stringBuilder.append(" : ");
            for (int i = 0; i < car.getPosition(); i++) {
                stringBuilder.append("-");
            }
            System.out.println(stringBuilder.toString());
        });
        System.out.println();
    }
    public void printGameResult(List<Car> winnerList) {
        List<String> winnerNames = winnerList.stream().map(car -> car.getCarName()).toList();
        System.out.print("최종 우승자 : ");
        System.out.println(String.join(", ", winnerNames));
    }

    public void printCarNamesInputMessage() {
        System.out.println(NAME_INPUT_MESSAGE);
    }

    public void printStartRoundMessage(){
        System.out.println(START_ROUND_MESSAGE);
    }

    public void printRoundNumberInputMessage() {
        System.out.println(ROUND_NUMBER_INPUT_MESSAGE);
    }
}
