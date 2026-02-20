package builder.builders;

public class HamburgerBuilder implements Builder{


          private Hamburger hamburger;

          public HamburgerBuilder(){}
          @Override
          public void reset() {
                    this.hamburger = new Hamburger();
          }  

          @Override
          public void setBread(String type) {
                    this.hamburger.setBread(type);
          }
          @Override
          public void setMeat(String type) {
                    this.hamburger.setMeat(type);
          }
          @Override
          public void setCheese(String type) {
                    this.hamburger.setCheese(type);
          }
          @Override
          public void setPickles(boolean yeaaaaah) {
                    this.hamburger.setPickles(yeaaaaah);
          }

          public Hamburger getHamburger() {
                    return hamburger;
          }
}
