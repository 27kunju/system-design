package creationalPattern.Builder;

public class Main {
    public static void main(String[] args) {
        Pizza pizza = new pizzaBuilder("large").crust("thin").toppings("cheese", "onions").buildPizza();

        System.out.println(pizza);

        Pizza pizza1 = new pizzaBuilder("medium").crust("thick").sauce("tomoto mint sauce").buildPizza();
        System.out.println(pizza1);
    }
}
