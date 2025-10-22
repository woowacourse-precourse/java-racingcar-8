package racingcar.model;

public class Racer
{
    private final String name;
    private int status;

    public Racer(String name)
    {
        this.name = name;
        this.status = 0;
    }

    public void move()
    {
        this.status += 1;
    }

    public String getName()
    {
        return this.name;
    }

    public int getStatus()
    {
        return this.status;
    }
}
