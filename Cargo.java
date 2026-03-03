abstract class Cargo {

    protected String name;

    public Cargo(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    @Override
    public String toString(){
        return getClass().getSimpleName() + ": " + name;
    }

}