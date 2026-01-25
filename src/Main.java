public class Main {
    public static void main(String[] args){
        Engine e1 = new Engine(600);
        Engine e2= new Engine(1000);
        Engine e3 =new Engine(300);

        Motorcycle m1 = new Motorcycle("RED",e1);
        System.out.println(m1.getColor());
        Motorcycle m2 = new Motorcycle("BLUE",e2);
        System.out.println(m2.getColor());
        Motorcycle m3 = new Motorcycle("Black",e3);
        System.out.println(m3.getColor());

    }
}
