package builder.director;

import builder.builders.Hamburger;
import builder.builders.HamburgerBuilder;

public class Main {
    public static void main(String[] args) {
        Director director = new Director();
        HamburgerBuilder hamburger1 = new HamburgerBuilder();
        HamburgerBuilder hamburger2 = new HamburgerBuilder();
        
        director.makeCheeseBurger(hamburger1);
        director.makePremiumBurger(hamburger2);

        Hamburger cheese = hamburger1.getHamburger();
        Hamburger premium = hamburger2.getHamburger();

        System.out.println(cheese.toString());
        System.out.println(premium.toString());

    }
}