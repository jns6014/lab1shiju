
/**
 * Project: Lab 1 - Motorcycle
 * Purpose Details: Represents a motorcycle
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 01/22/2026
 * Last Date Changed: 01/25/2026
 * Revision: 1
 */
public class Motorcycle {
    /**
     * Color of the motorcycle.
     */
    private String color;
    /**
     * Engine used by the motorcycle.
     */
    private Engine engine;
    /**
     * Frame of the motorcycle.
     */
    private Frame frame;
    /**
     * Wheel of the motorcycle.
     */
    private Wheel wheel;
    /**
     * Constructor for Motorcycle.
     * @param color1 motorcycle color
     * @param engine engine object
     * @param frame frame object
     * @param wheel wheel object
     */
    public Motorcycle(String color1, Engine engine, Frame frame, Wheel wheel) {
        this.color = color1;
        this.engine = engine;
        this.frame = frame;
        this.wheel = wheel;
    }
    /**
     * Gets the motorcycle color.
     * @return color
     */
    public String getColor() {
        return color;
    }
    /**
     * Sets the motorcycle color.
     * @param color motorcycle color
     */
    public void setColor(String color) {
        this.color = color;
    }
    /**
     * Gets the engine.
     * @return engine
     */
    public Engine getEngine() {
        return engine;
    }
    /**
     * Sets the engine.
     * @param engine engine object
     */
    public void setEngine(Engine engine) {
        this.engine = engine;
    }
    /**
     * Gets the frame.
     * @return frame
     */
    public Frame getFrame() {
        return frame;
    }
    /**
     * Sets the frame.
     * @param frame frame object
     */
    public void setFrame(Frame frame) {
        this.frame = frame;
    }
    /**
     * Gets the wheel.
     * @return wheel
     */
    public Wheel getWheel() {
        return wheel;
    }
    /**
     * Sets the wheel.
     * @param wheel wheel object
     */
    public void setWheel(Wheel wheel) {
        this.wheel = wheel;
    }
}
