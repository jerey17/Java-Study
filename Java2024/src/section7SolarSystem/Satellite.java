package section7SolarSystem;

public class Satellite extends Planet{
    private Planet planet;

    public Satellite(String pName,double pSize,double oSize,double sp,double ang,Planet p){
        super(pName,pSize,oSize,sp,ang);
        planet = p;
    }

    public double getXpos(){return planet.getXpos() + super.getXpos();}
    public double getYpos(){return planet.getYpos() + super.getYpos();}


}
