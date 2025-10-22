package racingcar.server.port.in;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import racingcar.common.Response;
import racingcar.server.service.CarService;

public class SaveHandler {
    public static final String SPILITOR = ",";
    private final CarService service;

    public SaveHandler(CarService service) {
        this.service = service;
    }

    public Response<Void> saveCarNames(String readLine) {
        validate(readLine, name -> name.isBlank()||name.length() > 5);
        List<String> names = Arrays.asList(readLine.split(SPILITOR));
        service.save(names);
        return ()->null;
    }
    private void validate(String readLine, Predicate<String> condition) {
        String[] carNames = readLine.split(SPILITOR);
        boolean isError = Arrays.stream(carNames)
                .anyMatch(condition);
        if(isError||readLine.equals(SPILITOR)) {
            throw new IllegalArgumentException("차 이름길이는 각 0 초과 5이하여야 한다.");
        }

        if(carNames.length!= Arrays.stream(carNames).distinct().count())
            throw new IllegalArgumentException("차이름이 중복되었습니다.");
    }
}
