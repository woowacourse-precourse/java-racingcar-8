package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.HashMap;
import java.util.List;


public class Application {
    public static void main(String[] args) {
        // 출력
        ConsolePrinter.initPrint();
        String input = Console.readLine();
        // (1) " " 공백값, (2) 구분자(",") 일치 여부, (3) "," 연속됨 검증
        String[] inputs = CarNameValidator.validateInput(input);
        // 차 이름 리스트
        List<String> names = StringParser.parseCarNames(inputs);

        // 시도 횟수
        ConsolePrinter.roundNumberPrint();
        String rawTimes = Console.readLine();
        int times = StringParser.parseRoundNumber(rawTimes);


        RacingPlayer racingPlayer = new RacingPlayer(names, times);
        // 전진 연산 + 자료구조에 저장
        HashMap<CarKey, Integer> records = racingPlayer.raceAndSaveResult();
        // 결과 출력
        ConsolePrinter.printRacingResult(records, names, times);

        // 우승자 출력
        // 사람별로 score 다 더하기
        // 이름과 ", " 으로 출력하기
        List<String> winners = racingPlayer.calculateTotalScores();

        // 우승지 출력
        ConsolePrinter.printWinners(winners);
    }
}

