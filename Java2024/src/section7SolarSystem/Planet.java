package section7SolarSystem;

import section6.MyCanvas;
import section6.SolarSystem;
import javafx.scene.image.Image;

public class Planet {
    protected double pX , pY;
    protected double planetSize;
    protected double speed;
    protected double OrbitSize;
    protected Image planetName;
    protected String showName;
    protected double planetAngle;
    protected double currentAngle;

    public Planet(){}
    public Planet(String pName,double pSize,double oSize,double sp,double ang){
        planetName = new Image(getClass().getResourceAsStream(pName+".png"));
        showName = pName;
        planetSize = pSize;
        OrbitSize = oSize;
        speed = sp;
        planetAngle = ang;
    }

    public void updateSystem(double tAng){
        currentAngle = (planetAngle + speed*tAng)%(2*Math.PI);
        pX = OrbitSize * Math.cos(currentAngle);
        pY = OrbitSize * Math.sin(currentAngle);
    }

    public double getXpos(){return pX = OrbitSize * Math.cos(currentAngle);}
    public double getYpos(){return pY = OrbitSize * Math.sin(currentAngle);}

    public void drawPlant(SolarSystem s, MyCanvas mc){
        mc.clearCanvas();
        s.drawImage(mc,planetName,pX,pY,planetSize);
    }

    public String toString(){
        String s = "";
        double eCurrentAngle = Math.toDegrees(currentAngle);
        s += showName + " at " + currentAngle + " degree ";
        return s;
    }

}
