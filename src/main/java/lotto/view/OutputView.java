package lotto.view;

import lotto.domain.*;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {
    private static final String PURCHASE_COUNT_FORMAT = "\n%d개를 구매했습니다.%n";
    private static final String LOTTO_FORMAT = "[%s]";
    private static final String NUMBER_DELIMITER = ", ";
    private static final String STATISTICS_HEADER = "\n당첨 통계\n---";
    private static final String RANK_FORMAT = "%s - %d개";
    private static final String PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다.";

    public void printPurchaseCount(int count) {
        System.out.printf(PURCHASE_COUNT_FORMAT, count);
    }

    public void printLottos(List<Lotto> lottos) {
        lottos.forEach(this::printLotto);
    }

    private void printLotto(Lotto lotto) {
        var numbers = lotto.getNumbers().stream()
                .map(LottoNumber::value)
                .map(String::valueOf)
                .collect(Collectors.joining(NUMBER_DELIMITER));

        System.out.println(String.format(LOTTO_FORMAT, numbers));
    }

    public void printStatistics(LottoResult result, Money purchaseAmount) {
        System.out.println(STATISTICS_HEADER);
        printRankStatistics(result);
        printProfitRate(result, purchaseAmount);
    }

    private void printRankStatistics(LottoResult result) {
        printRank(Rank.FIFTH, result);
        printRank(Rank.FOURTH, result);
        printRank(Rank.THIRD, result);
        printRank(Rank.SECOND, result);
        printRank(Rank.FIRST, result);
    }

    private void printRank(Rank rank, LottoResult result) {
        var description = getRankDescription(rank);
        var count = result.getCountByRank(rank);
        System.out.println(String.format(RANK_FORMAT, description, count));
    }

    private String getRankDescription(Rank rank) {
        return switch (rank) {
            case FIRST -> "6개 일치 (2,000,000,000원)";
            case SECOND -> "5개 일치, 보너스 볼 일치 (30,000,000원)";
            case THIRD -> "5개 일치 (1,500,000원)";
            case FOURTH -> "4개 일치 (50,000원)";
            case FIFTH -> "3개 일치 (5,000원)";
            case NONE -> "";
        };
    }

    private void printProfitRate(LottoResult result, Money purchaseAmount) {
        var totalPrize = result.calculateTotalPrize();
        var profitRate = purchaseAmount.calculateProfitRate(totalPrize);
        System.out.println(String.format(PROFIT_RATE_FORMAT, profitRate));
    }
}
