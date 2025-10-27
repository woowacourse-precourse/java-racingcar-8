package racingcar.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class NameTest {
    @Test
    void nameCannotBeEmpty() {
        assertThrows(IllegalArgumentException.class,() -> Name.create(""));
    }

    @Test
    void nameCannotContainWhitespace() {
        assertThrows(IllegalArgumentException.class,() -> Name.create("car, "));
    }

    @Test
    void nameCannotExceedMaxLength() {
        assertThrows(IllegalArgumentException.class,() -> Name.create("car,car"));
    }

    @Test
    void validNameCreateSuccessfully() {
        Name name = Name.create("pobi");
        assertEquals("pobi",name.getCarName());
    }

}