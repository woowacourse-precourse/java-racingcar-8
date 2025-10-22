package racingcar.server.port.out;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.IntStream;

public class RandomGeneratorNumber implements GeneratorNumber{
    private static final int MIN_VALUE= 0;
    private static final int MAX_VALUE= 9;

    @Override
    public List<Integer> getList(int size) {
        return IntStream.range(0, size)
                .mapToObj(i-> Randoms.pickNumberInRange(MIN_VALUE,MAX_VALUE))
                .toList();
    }
}
