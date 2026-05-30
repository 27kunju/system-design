package StructuralPattern.DecoratorPattern;

public abstract class Beverage {

    String bevarageName = "";

    String getBevarageName() {
        return bevarageName;
    }

    abstract int getBeveragePrice();


}
