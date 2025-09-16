public class Main {
    public static void main(String[] args) {
        DrinkDirector director = new DrinkDirector();
        DrinkBuilder builder = new ConcreteDrinkBuilder();

        Drink mojito = director.constructMojito(builder);
        System.out.println(mojito);

        Drink AppleJuice = director.constructAppleJuice(builder);
        System.out.println(AppleJuice);
    }
}
