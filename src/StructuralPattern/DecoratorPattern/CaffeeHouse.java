package StructuralPattern.DecoratorPattern;

public class CaffeeHouse {
    public static void main(String[] args) {
        Beverage beverage = new Espresso();
        System.out.println(beverage.getBevarageName());
        System.out.println(beverage.getBeveragePrice());

        beverage = new Milk(beverage);
        System.out.println("after decorating with milk");
        System.out.println(beverage.getBevarageName());
        System.out.println(beverage.getBeveragePrice());

        beverage = new Caromel(beverage);
        System.out.println("after decorating with double caromel");

        System.out.println(beverage.getBevarageName());
        System.out.println(beverage.getBeveragePrice());




    }
}
