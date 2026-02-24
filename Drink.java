abstract class Drink {
    protected int id;
    protected String name;
    protected double price;

    public Drink(int id, String name,double price){
        this.id=id;
        this.name=name;
        this.price=price;
    }
    public abstract double calculatePrice(
            );

    public void displayInfo(){
        System.out.println("ma do uong: "+id+"- ten do uong:"+name+"- gia goc:"+price);
    }
}
