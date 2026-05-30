package creationalPattern.factory;

public class IcecreamFactory {
    static Icecream icecream = null;

    public static Icecream createIcecream(String flavour, String toppings, boolean isCone) {
        if (flavour.equalsIgnoreCase("vanilla")) {
            icecream=  new VanillaIcecream(flavour, toppings, isCone);
        } else if (flavour.equalsIgnoreCase("chocolate")) {
            icecream=  new ChocolateIcecream(flavour, toppings, isCone);
        }else{
            throw new IllegalArgumentException("Invalid flavour"+ flavour);
        }

        return icecream;
    }


}
