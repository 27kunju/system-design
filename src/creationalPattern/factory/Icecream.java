package creationalPattern.factory;

public class Icecream {
    private String flaour;

    private String toppings;

    private boolean isCone;

    public Icecream(String flaour,  String toppings, boolean isCone) {
        this.flaour = flaour;
        this.toppings = toppings;
        this.isCone = isCone;
    }

    public String getFlaour() {
        return flaour;
    }

    public boolean isCone() {
        return isCone;
    }

    public String getToppings() {
        return toppings;
    }
}
