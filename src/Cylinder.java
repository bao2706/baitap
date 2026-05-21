import java.awt.*;

public class Cylinder extends Circle{
    double height;
    public Cylinder(double bankinh ,String color,double height ){
        super(bankinh, color);
        this.height= height;
    }
    @Override
    public double dienTich() {
        if (bankinh == 0) {
            System.out.println("banKinh ko hop le");
        }
        return 2 * bankinh * py * height;
    }
    @Override
    public String toString1(){
        System.out.println("BK " +bankinh);
        System.out.println("CL " +color);
        System.out.println("DT " + dienTich());
        return "";
    }
    public double theTich(){
        return 2*dienTich()+dienTich()*height;
    }
}
