package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class WinnersTest {

    @Test
    void findTest() {

        assertThat(Winners.find(1,new int[][]{{1,0,0}}, new String[] {"a","b","c"},3).toString()).isEqualTo("a");
        assertThat(Winners.find(1,new int[][]{{1,1,0}}, new String[] {"a","b","c"},3).toString()).isEqualTo("a, b");


    }
}