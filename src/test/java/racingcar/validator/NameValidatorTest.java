package racingcar.validator;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class NameValidatorTest {

    @ParameterizedTest(name ="이름이 \"{0}\"와 같은 공란인 경우 예외 발생")
    @ValueSource(strings = {"", "  ","\n","\t"})
    void validateNameEmpty(String name){
        List<String> names = List.of("alpha", name);

        assertThatThrownBy(() -> NameValidator.validate(names))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("이름은 필수값입니다.");
    }

    @ParameterizedTest(name = "\"{0}\" 은 5자를 초과하므로 예외 발생")
    @ValueSource(strings = {"sponge bob","patrick","krusty crab"})
    void validateNameLengthTest(String name) {
        List<String> names = List.of("test",name);

        assertThatThrownBy(() -> NameValidator.validate(names))
            .isInstanceOf(IllegalArgumentException.class).hasMessage("이름은 5자 이하만 가능합니다.");
    }
}