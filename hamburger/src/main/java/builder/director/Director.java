package builder.director;

import builder.builders.Builder;

public class Director {

          public void makeCheeseBurger(Builder builder){
                    builder.reset();
                    builder.setBread("Normal");
                    builder.setMeat("Cow");
                    builder.setCheese("Chedar");
                    builder.setPickles(true);
          }

          public void makePremiumBurger(Builder builder){
                    builder.reset();
                    builder.setBread("Premium bread");
                    builder.setMeat("Wagyuu meat");
                    builder.setCheese("Monterrey Jack");
                    builder.setPickles(true);
          }
}
