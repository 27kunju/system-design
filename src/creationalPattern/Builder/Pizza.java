package creationalPattern.Builder;

import java.util.List;
import java.util.Objects;

public class Pizza {
    private String size;
    private String crust;
    private String sauce;
    private List<String> toppings;

    public Pizza( String size, String crust, String sauce,List<String> toppings) {
        this.size = size;
        this.crust = crust;
        this.sauce = sauce;
        this.toppings = toppings;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pizza pizza = (Pizza) o;
        return Objects.equals(size, pizza.size) && Objects.equals(crust, pizza.crust) && Objects.equals(sauce, pizza.sauce) && Objects.equals(toppings, pizza.toppings);
    }

    @Override
    public int hashCode() {
        return Objects.hash(size, crust, sauce, toppings);
    }

    @Override
    public String toString() {
        return "creationalPattern.Builder.Pizza{" +
                "crust='" + crust + '\'' +
                ", size='" + size + '\'' +
                ", sauce='" + sauce + '\'' +
                ", toppings=" + toppings +
                '}';
    }
}
