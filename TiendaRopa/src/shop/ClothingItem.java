package shop;

public class ClothingItem {
    private String name;
    private double price;
    private char size;
    public ClothingItem(String name, double price, char size){
        this.name = name;
        this.price = price;
        if ((size=='L') || (size=='M')|| (size=='S')){
            this.size = size;
        }else {
            this.size = 'S';
        }
    }
    public String getName() {
        return name;
    }
    public double getPrice(){
        return  price;
    }
    public char getSize(){
        return  size;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setPrice(double price){
        this.price =price;
    }
    public void setSize(char size){
        if ((size=='L') || (size=='M')|| (size=='S')){
            this.size = size;
        }
    }
    @Override
    public String toString(){
        return (name + ", " + price +", " + size+".");
    }
}
