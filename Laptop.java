public class Laptop extends Electronics{
    private String processorType;

    public Laptop(String name, String originPlanet, double powerConsumption, String processorType){
        super(name, powerConsumption);
        this.processorType = processorType;
    }

    public String getProcessorType(){
        return processorType;
    }

}
