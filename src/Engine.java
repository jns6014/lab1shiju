/**
 * Project: Lab 1 - Motorcycle
 * Purpose Details: Represents a motorcycle engine
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 01/22/2026
 * Last Date Changed: 01/25/2026
 * Revision: 1
 */
public class Engine {
    /**
     * Engine displacement in CC.
     */
    private int cc;
    /**
     * Constructor for Engine.
     * @param cc engine displacement
     */
    public Engine(int cc) {
        this.cc = cc;
    }
    /**
     * Gets the engine displacement.
     * @return cc
     */
    public int getCc() {
        return cc;
    }
    /**
     * Sets the engine displacement.
     * @param cc engine displacement
     */
    public void setCc(int cc) {
        this.cc = cc;
    }
}