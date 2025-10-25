package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Objects;

public class RuleBasedEngine implements Engine {
    // Constants

    // Fields
    private final Rule rule;

    // Public constructor
    public RuleBasedEngine(Rule providedRule) {
        this.rule = Objects.requireNonNull(providedRule, "Rule은 null일 수 없습니다.");
    }

    // Public methods
    @Override
    public boolean isMovable() {
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        return rule.isSatisfiedBy(randomNumber);
    }
}
