package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.LottoNumber;
import lotto.domain.Money;

import java.util.Arrays;
import java.util.List;

public class InputView {
    private static final String PURCHASE_AMOUNT_PROMPT = "구입금액을 입력해 주세요.";
    private static final String WINNING_NUMBERS_PROMPT = "\n당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_PROMPT = "\n보너스 번호를 입력해 주세요.";
    private static final String NUMBER_DELIMITER = ",";

    public Money readPurchaseAmount() {
        System.out.println(PURCHASE_AMOUNT_PROMPT);
        var input = Console.readLine();
        return parsePurchaseAmount(input);
    }

    private Money parsePurchaseAmount(String input) {
        try {
            var amount = Integer.parseInt(input.trim());
            return Money.from(amount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    public List<Integer> readWinningNumbers() {
        System.out.println(WINNING_NUMBERS_PROMPT);
        var input = Console.readLine();
        return parseWinningNumbers(input);
    }

    private List<Integer> parseWinningNumbers(String input) {
        try {
            return Arrays.stream(input.split(NUMBER_DELIMITER))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.");
        }
    }

    public LottoNumber readBonusNumber() {
        System.out.println(BONUS_NUMBER_PROMPT);
        var input = Console.readLine();
        return parseBonusNumber(input);
    }

    private LottoNumber parseBonusNumber(String input) {
        try {
            var number = Integer.parseInt(input.trim());
            return LottoNumber.from(number);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
    }
}
