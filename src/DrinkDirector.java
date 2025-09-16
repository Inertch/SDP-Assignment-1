public class DrinkDirector {

    public Drink constructMojito(DrinkBuilder builder) {
        return builder
                .setName("Mojito")
                .setAlcoholLevel(14.0)
                .setCarbonated(true)
                .setFlavor("Lime")
                .setContainer("Glass")
                .setVolume(250)
                .build();
    }
    public Drink constructAppleJuice(DrinkBuilder builder) {
        return builder
                .setName("Apple Juice")
                .setAlcoholLevel(0.0)
                .setCarbonated(false)
                .setFlavor("Apple")
                .setContainer("Carton Box")
                .setVolume(950)
                .build();
    }
}