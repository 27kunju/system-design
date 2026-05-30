package creationalPattern.factory;

public class iceCreamMain {
    public static void main(String[] args) {
        Icecream vanillaCup = new Icecream("vanilla", "fresh fruits", false);
//        System.out.println("Vanilla Cup:"+ vanillaCup.getFlaour() + "is served with" + vanillaCup.getToppings());

        /*
        If we create other icecream of different flavour

        it will be code duplicate
         */

        Icecream chocolateCone = new Icecream("chocolate", "browie", true);

        Icecream vanillaCup2 = IcecreamFactory.createIcecream("vanilla", "nuts", false);
        Icecream chocolateCup2  = IcecreamFactory.createIcecream("chocolate", "brownie", true);
        System.out.println("Vanilla Cup:"+ vanillaCup2.getFlaour() + "is served with" + vanillaCup2.getToppings());





    }
}
