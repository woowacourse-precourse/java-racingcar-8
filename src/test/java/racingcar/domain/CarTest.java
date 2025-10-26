package racingcar.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CarTest {

    private Car car;

    @BeforeEach
    void setUp() {
        car = new Car("name");
    }

    @Test
    @DisplayName("이름 길이 초과 시 예외 발생")
    void testCarNameLengthExceeded() {
        assertThrows(IllegalArgumentException.class, () -> new Car("longNameExceedsFive"));
    }

    @Test
    @DisplayName("정상 이름으로 객체 생성 확인")
    void testCarCreationSuccess() {
        assertNotNull(car);
        assertEquals(0, car.getPosition());
    }

    @Test
    @DisplayName("이동 기준값(4 이상) 충족 시 위치가 1 증가")
    void testMoveConditionSuccess() {
        int successNumber = 4;

        car.tryToMove(successNumber);

        assertEquals(1, car.getPosition());
    }

    @Test
    @DisplayName("이동 기준값(3 이하) 미충족 시 위치는 0 유지")
    void testMoveConditionFailure() {
        int failureNumber = 3;
        Car car = new Car("woni");

        car.tryToMove(failureNumber);

        assertEquals(0, car.getPosition());
    }

    @Test
    @DisplayName("copy()는 현재 상태(이름, 위치)를 가진 새로운 인스턴스를 반환한다")
    void testCopy() {
        Car originalCar = new Car("pobi");
        originalCar.tryToMove(4);
        originalCar.tryToMove(5);

        Car copiedCar = originalCar.copy();

        assertEquals(originalCar.getName(), copiedCar.getName());
        assertEquals(originalCar.getPosition(), copiedCar.getPosition());

        assertNotSame(originalCar, copiedCar);

        copiedCar.tryToMove(9);

        assertEquals(2, originalCar.getPosition());
        assertEquals(3, copiedCar.getPosition());
    }


}