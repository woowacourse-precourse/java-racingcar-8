package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        try {
            String carNamesInput = getCarNamesInput();
            int rounds = getRoundsInput();
            
            RacingGame game = new RacingGame(carNamesInput);
            game.play(rounds);
            game.announceWinner();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }
    
    private static String getCarNamesInput() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름이 입력되지 않았습니다.");
        }
        
        return input;
    }
    
    private static int getRoundsInput() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();
        
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수가 입력되지 않았습니다.");
        }
        
        int rounds = parseRounds(input);
        validatePositiveRounds(rounds);
        
        return rounds;
    }
    
    private static int parseRounds(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
    
    private static void validatePositiveRounds(int rounds) {
        if (rounds < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }
    }
}
