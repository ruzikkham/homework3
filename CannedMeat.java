public class CannedMeat extends Food{
    private String meatType;

    public CannedMeat(String name, double weight, String meatType){
        super(name, weight);
        this.meatType = meatType;
    }

    public String getMeatType(){
        return meatType;
    }
}
