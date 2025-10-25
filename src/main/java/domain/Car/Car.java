package domain.Car;

public class Car {
    
    int advanceCount = 0;
    String carName;
    
    public Car(String carName) {
        this.carName = carName;
    }
    
    public int getAdvanceCount() {
        return advanceCount;
    }
    
    public String getCarName() {
        return carName;
    }
    
    public void addAdvanceCount() {
        this.advanceCount++;
    }
    
}
