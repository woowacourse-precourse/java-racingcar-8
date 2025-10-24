package racingcar;

public class Car {
    private int location;
    private String name;

    public Car(String name) {
        this.name = name;
        this.location=0;
    }

    public void forward(){
        this.location++;
    }

    public void printCarLocation(){
        System.out.print(name +" : ");
        for(int i=0;i<location;i++){
            System.out.print("-");
        }
        System.out.println();
        System.out.println();
    }

    public int getLocation(){
        return this.location;
    }

    public String getName() {
        return name;
    }
}
