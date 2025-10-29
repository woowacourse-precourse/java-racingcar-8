package racingcar.validator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CarValidate {

    public static void validateDuplicateCarName(List<String> carNameList){
        Set<String> carNameSet = new HashSet<>();

        carNameList.forEach(carName -> {
            if(!carNameSet.add(carName)){
                throw new IllegalArgumentException("중복된 이름이 있습니다.");
            }
        });
    }
}
