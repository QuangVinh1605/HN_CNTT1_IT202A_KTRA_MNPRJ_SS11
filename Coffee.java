public class Coffee(int id, String name, double price,boolean hasMilk){
    super(id,name,price);
    this.hasMilk= hasMilk;

    @Override
    public double calculatePrice(){
        if (hasMilk){
            return price +5;

        }else{
            return price;
        }
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("co sua: "+(hasMilk ?"co":"khong"));
        System.out.println("gia thuc te" +calculatePrice());
    }
}