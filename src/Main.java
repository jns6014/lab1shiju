/**
 * Project: Lab 1 - Motorcycle
 * Purpose Details: Program entry point
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 01/22/2026
 * Last Date Changed: 01/25/2026
 * Revision: 1
 */
public class Main {

    public static void main(String[] args) {
        Frame f1 = new Frame(Material.STEEL);
        Wheel w1 = new Wheel(17);
        Engine e1 = new Engine(600);
        Motorcycle m1 = new Motorcycle("RED", e1, f1, w1);

        System.out.println(m1.getColor());
        System.out.println(m1.getEngine().getCc());
        System.out.println(m1.getFrame().getMaterial());
        System.out.println(m1.getWheel().getSize());

        Frame f2 = new Frame(Material.TITANIUM);
        Wheel w2 = new Wheel(17);
        Engine e2 = new Engine(1000);
        Motorcycle m2 = new Motorcycle("BLUE", e2, f2, w2);

        System.out.println(m2.getColor());
        System.out.println(m2.getEngine().getCc());
        System.out.println(m2.getFrame().getMaterial());
        System.out.println(m2.getWheel().getSize());

        Frame f3 = new Frame(Material.CARBON_FIBER);
        Wheel w3 = new Wheel(16);
        Engine e3 = new Engine(300);
        Motorcycle m3 = new Motorcycle("BLACK", e3, f3, w3);

        System.out.println(m3.getColor());
        System.out.println(m3.getEngine().getCc());
        System.out.println(m3.getFrame().getMaterial());
        System.out.println(m3.getWheel().getSize());
    }
}
