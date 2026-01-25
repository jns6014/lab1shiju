
public class Motorcycle {
    private final String color;
    private final Engine engine;
    private final Frame frame;
    private final Wheel wheel;

    public Motorcycle(String color1, Engine engine, Frame frame, Wheel wheel){
        this.color = color1;
        this.engine = engine;
        this.frame=frame;
        this.wheel = wheel;
    }
    public String getColor(){
        return this.color;
    }
    public Engine getEngine() {
        return this.engine;
    }
    public Frame getFrame() {
        return this.frame;
    }
    public Wheel getWheel(){
        return this.wheel;
    }
}
