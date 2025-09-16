public class ConcreteDrinkBuilder implements DrinkBuilder {
    private final Drink drink = new Drink();

    @Override
    public DrinkBuilder setName(String name) {
        drink.setName(name);
        return this;
    }
    @Override
    public DrinkBuilder setAlcoholLevel(double alcoholLevel) {
        drink.setAlcoholLevel(alcoholLevel);
        return this;
    }

    @Override
    public DrinkBuilder setCarbonated(boolean carbonated) {
        drink.setCarbonated(carbonated);
        return this;
    }

    @Override
    public DrinkBuilder setFlavor(String flavor) {
        drink.setFlavor(flavor);
        return this;
    }

    @Override
    public DrinkBuilder setContainer(String container) {
        drink.setContainer(container);
        return this;
    }

    @Override
    public DrinkBuilder setVolume(double volume) {
        drink.setVolume(volume);
        return this;
    }

    @Override
    public Drink build() {
        return drink;
    }
}
