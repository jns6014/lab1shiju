public class Motorcycle {

    private final String color;
    private final Engine engine;

    public Motorcycle(String color1, Engine engine){
        this.color = color1;
        this.engine = engine;
    }

    public String getColor(){
        return this.color;
    }
    public Engine getEngine() {
        return engine;
    }
}
