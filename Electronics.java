abstract class Electronics extends Cargo {

    private double powerConsumption;

    public Electronics(String name,  double powerConsumption){
        super(name);
        this.powerConsumption = powerConsumption;
    }

    public double getPowerConsumption(){
        return powerConsumption;
    }
}
