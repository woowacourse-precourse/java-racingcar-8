package racingcar;

import static org.assertj.core.api.Assertions.assertThat;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class nullTracksTest {

    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }


    @Test
    void printDistanceTest1() {
        Tracks.print(0,new int[][] {{0,0},{0,1}},new String[]{"pobi","woni"},2);
        assertThat(outputStreamCaptor.toString().trim()).doesNotContain("-");

    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
    }
}

class normTracksTest {

    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }


    @Test
    void printDistanceTest2() {
        Tracks.print(1,new int[][] {{0,0},{0,1}},new String[]{"pobi","woni"},2);
        assertThat(outputStreamCaptor.toString().trim()).contains("-");

    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
    }
}


class normTracksTest2 {

    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }


    @Test
    void printDistanceTest3() {
        Tracks.print(2,new int[][] {{0,0},{0,1},{0,2}},new String[]{"pobi","woni"},2);
        assertThat(outputStreamCaptor.toString().trim()).contains("--");

    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
    }
}