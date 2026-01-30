package Lambdaa;

public interface Drawable {
    public  void draw();//interfacede metodlar avtomatik abstract olur deye keyword yazmiriq

     int a=5;//avtomatik public static final oldu
    String s="Zahid";
     default double sum(double x, double y){
       double z=x+y;
      return z;
    }

}
