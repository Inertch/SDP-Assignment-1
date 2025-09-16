public interface DrinkBuilder {
    DrinkBuilder setName(String name);
    DrinkBuilder setAlcoholLevel(double alcoholLevel);
    DrinkBuilder setCarbonated(boolean carbonated);
    DrinkBuilder setFlavor(String flavor);
    DrinkBuilder setContainer(String containerType);
    DrinkBuilder setVolume(double volume);
    Drink build();
}
