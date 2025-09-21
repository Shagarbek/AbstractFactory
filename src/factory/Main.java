package factory;

public class Main {
    public static void main(String[] args) {
        Chef chef1 = new Chef(new BauyrsaqFactory());
        chef1.makeMeal();

        System.out.println("------");

        Chef chef2 = new Chef(new BeshbarmakFactory());
        chef2.makeMeal();
    }
}
