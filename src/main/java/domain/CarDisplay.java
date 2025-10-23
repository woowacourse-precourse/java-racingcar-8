package domain;

public class CarDisplay {

    public static void display(Car car) {
        System.out.println(car.getName() + " : " + "-".repeat(car.getMoveCount()));
    }
}
