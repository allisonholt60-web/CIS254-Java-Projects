package ArraysOfObjects;
public class FruitBasket {
    String name;
    int noofitems;
    public FruitBasket(){
        this.name= " ";
        this.noofitems=0;
    }
    public FruitBasket (String name, int noofitems){
        this.name=name;
        this.noofitems=noofitems;

    }

}
public class FruitsArrayofObjects{
    public static void main(String[]Args){
        String[] fruits=new String[3];
        fruits[0]="apple";
        fruits[1]="banana";
        fruits[2]="strawberries";
        for (int i=0;i<fruits.length, i++){
            System.out.print(fruits[i]+"");
        }
        FruitBasket b1=new FruitBasket("apple", 5);
        FruitBasket b2=new FruitBasket("banana", 3);
        FruitBasket b3=new FruitBasket("strawberries", 7);
    }
}
