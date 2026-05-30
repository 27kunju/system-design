package StructuralPattern.DecoratorPattern;

public class Cappuccino extends Beverage{
    public Cappuccino(){
        bevarageName = "Cappuccino";
    }


    @Override
    int getBeveragePrice() {
        return 12;
    }
}
