package StructuralPattern.DecoratorPattern;

public class Caromel extends IngredientDecorator{
    Beverage beverage;

    public Caromel(Beverage beverage){
        this.beverage = beverage;
    }
    @Override
    String getBeveraName() {
        return beverage.getBevarageName() + "with caromel";
    }

    @Override
    int getBeveragePrice() {
        return beverage.getBeveragePrice() + 5;
    }
}
