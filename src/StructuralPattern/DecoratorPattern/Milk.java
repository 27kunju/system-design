package StructuralPattern.DecoratorPattern;

public class Milk extends IngredientDecorator{

    Beverage beverage;

    public Milk(Beverage beverage){
        this.beverage = beverage;
    }


    @Override
    String getBeveraName() {
        return beverage.getBevarageName() + " with milk";
    }

    @Override
    int getBeveragePrice() {
        return beverage.getBeveragePrice() + 2;
    }
}
