package builder.builders;

public class Hamburger {
          private String bread;
          private String meat;
          private String cheese;
          private boolean pickles;

          Hamburger(){} //privado a nivel de paquete

          public String getBread() {
                    return bread;
          }

          public void setBread(String bread) {
                    this.bread = bread;
          }

          public String getMeat() {
                    return meat;
          }

          public void setMeat(String meat) {
                    this.meat = meat;
          }

          public String getCheese() {
                    return cheese;
          }

          public void setCheese(String cheese) {
                    this.cheese = cheese;
          }

          public boolean isPickles() {
                    return pickles;
          }

          public void setPickles(boolean pickles) {
                    this.pickles = pickles;
          }

          public String toString(){
                    return "Bread: " + getBread()+"\n"+"Meat: "+getMeat()+"\n"+"Cheese: "+getCheese()+"\n"+"With Pickles: "+isPickles()+"\n";
          }

}
