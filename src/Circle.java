public class Circle {
    protected double bankinh;
    final static double py= 3.14;
    protected String color;
    public Circle(double bankinh,String color){
        this.bankinh = bankinh;
        this.color = color;
    }
    public double setBK(double a){
        return bankinh = a;
    }
    public double GetBK(){
        return bankinh;
    }
    public String setCL(String a){
        return color = a;
    }
    public String getCL(){
        return color;
    }
    public double dienTich(){
        if(bankinh == 0){
            System.out.println("banKinh ko hop le");
        }
        return 2*bankinh*py;
    }

    public String toString1(){
        System.out.println("BK " +bankinh);
        System.out.println("CL " +color);
        System.out.println("DT " + dienTich());
        return "";
    }
}
