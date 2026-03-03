public class Fruit extends Food{

    private String color;

    public Fruit(String name, double weight, String color){
        super(name, weight);
        this.color = color;
    }
    public String getColor(){
        return color;
    }
}
