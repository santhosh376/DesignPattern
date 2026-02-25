package Decorator;

public class OrangeCone implements IceCream{

    //Base add on\
    private IceCream base;

    public OrangeCone(IceCream base) {
        this.base = base;
    }

    public OrangeCone(){
    }
    @Override
    public int getCost() {
        if(base == null) return 10;
        return base.getCost() + 10;
    }

    @Override
    public String getDescription() {
        if(base == null) return "Orange Cone\n" ;
        return base.getDescription() + "Orange Cone\n";
    }
}
