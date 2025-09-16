public class Drink {
    private String name;
    private double alcoholLevel;
    private boolean carbonated;
    private String flavor;
    private String container;
    private double volume;

    public void setName(String name) {
        this.name = name;
    }

    public void setAlcoholLevel(double alcoholLevel) {
        this.alcoholLevel = alcoholLevel;
    }

    public void setCarbonated(boolean carbonated) {
        this.carbonated = carbonated;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public void setContainer(String container) {
        this.container = container;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    @Override
    public String toString() {
        return   name + " [Alcohol Level=" + alcoholLevel + "%, Carbonated=" + carbonated +
                ", Flavor=" + flavor + ", Container=" + container +
                ", Volume=" + volume + "ml]";
    }
}
