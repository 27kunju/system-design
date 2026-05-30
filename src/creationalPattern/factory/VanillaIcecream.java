package creationalPattern.factory;

public class VanillaIcecream extends Icecream {


    public VanillaIcecream(String flaour, String toppings, boolean isCone) {
        super("vanilla", toppings, isCone);
    }
}
