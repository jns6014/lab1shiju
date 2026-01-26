/**
 * Project: Lab 1 - Motorcycle
 * Purpose Details: Represents a motorcycle frame
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 01/22/2026
 * Last Date Changed: 01/25/2026
 * Revision: 1
 */
public class Frame {
    /**
     * Material used for the motorcycle frame.
     */
    private Material material;
    /**
     * Constructor for Frame.
     * @param material the frame material
     */
    public Frame(Material material) {
        this.material = material;
    }
    /**
     * Gets the frame material.
     * @return material
     */
    public Material getMaterial() {
        return material;
    }

    /**
     * Sets the frame material.
     * @param material the frame material
     */
    public void setMaterial(Material material) {
        this.material = material;
    }
}