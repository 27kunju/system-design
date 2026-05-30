package StructuralPattern.DecoratorPattern;

public class Espresso extends  Beverage{
    public Espresso(){
        bevarageName = "Espresso";
    }


    @Override
    int getBeveragePrice() {
        return 10;
    }
}
