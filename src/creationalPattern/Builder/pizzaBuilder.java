package creationalPattern.Builder;

import java.util.Arrays;
import java.util.List;

public class pizzaBuilder {
    private String size;
    private String crust;
    private String sauce;
    private List<String> toppings;

    public pizzaBuilder(String size){
        this.size = size;
    }

    public pizzaBuilder crust(String value){
        this.crust= value;
        return this;
    }

    public pizzaBuilder sauce(String value){
        this.sauce = value;
        return this;
    }

    public pizzaBuilder toppings(String... values){
        toppings = Arrays.asList(values);
        return this;


    }

    public Pizza buildPizza(){
        return new Pizza(size, crust, sauce,toppings);
    }












}
