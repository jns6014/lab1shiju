/**
 * Project: Lab 1 - Motorcycle
 * Purpose Details: Represents a motorcycle wheel
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 01/22/2026
 * Last Date Changed: 01/25/2026
 * Revision: 1
 */
public class Wheel {
    /**
     * Size of the wheel in inches.
     */
    private int size;
    /**
     * Constructor for Wheel.
     * @param size wheel size
     */
    public Wheel(int size) {
        this.size = size;
    }
    /**
     * Gets the wheel size.
     * @return size
     */
    public int getSize() {
        return size;
    }
    /**
     * Sets the wheel size.
     * @param size wheel size
     */
    public void setSize(int size) {
        this.size = size;
    }
}