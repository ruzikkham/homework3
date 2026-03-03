public class Phone extends Electronics{

    private String operatingSystem;

    public Phone(String name, double powerConsumption, String operatingSystem){
        super(name, powerConsumption);
        this.operatingSystem = operatingSystem;
    }

    public String getOperatingSystem(){
        return operatingSystem;
    }

}
