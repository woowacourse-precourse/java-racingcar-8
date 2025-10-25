package racingcar.client.task;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import racingcar.common.ClientRouter;
import racingcar.common.RouterName;

class SaveCarTaskSpyTest {

    @Test
    @DisplayName("차이름길이는 띄어쓰기 포함 5이하여야한다.")
    void test1(){
        Assertions.assertThatThrownBy(()->getTask("ㅂㅈㄷ   ").run())
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("차이름은 null이되면 안된다.")
    void test2(){
        Assertions.assertThatThrownBy(()->getTask(null).run())
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @CsvSource(value = {
            " , ",
            ", "
    },delimiter = '+')
    @DisplayName("차이름이 비어있으면 안된다.")
    void test3(String readLine) {
        Assertions.assertThatThrownBy(()->getTask(readLine).run())
                .isInstanceOf(IllegalArgumentException.class);
    }
    @ParameterizedTest
    @CsvSource(value = {
            "ㅂㅈㄷ,ㅂㅈㄷ",
            "ㅋ,ㅋ"
    },delimiter = '+')
    @DisplayName("차이름이 같으면  안된다.")
    void test5(String readLine) {
        Assertions.assertThatThrownBy(()->getTask(readLine).run())
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @CsvSource(value = {
            "ㅂㅈㄷ,ㅂㅈ",
            "ㅌㅊ,ㅋㅌ"
    },delimiter = '+')
    @DisplayName("나머지는 차량이름이 된다.")
    void test4(String readLine) {
        Assertions.assertThatThrownBy(()->getTask(readLine).run())
                .isInstanceOf(IllegalArgumentException.class);
    }

    TaskRunnable getTask(String readLine) {
        return new SaveCarTask(new CustomConsole() {
            @Override
            public String readLine() {
                return readLine;
            }
        }, new ClientRouter() {
            @Override
            public <T> T getResponse(RouterName route, String request, Class<T> type) {
                return null;
            }
        });
    }
}