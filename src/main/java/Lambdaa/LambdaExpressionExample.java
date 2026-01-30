package Lambdaa;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class LambdaExpressionExample {
    public static void main(String[] args) {
        int width=10;

//
//        Drawable d=new Drawable() { //anonim class i/edirik ve arxada class yaranir
//            @Override
//            public void draw() {
//                System.out.println("Drawing "+width);
//            }
//        };
//        d.draw();

        Drawable d=() ->System.out.println("Drawing "+width);//lambda ile daha temiz kod
        d.draw();
        System.out.println("-------------------");

        MyFunctionalInterface myFunctionalInterface=(a,b) ->System.out.println(a+b);
         myFunctionalInterface.addSum(22,43);

        System.out.println("----------------------");

        List<String> list=new ArrayList<String>();
        list.add("ankit");
        list.add("mayank");
        list.add("irfan");
        list.add("jai");

        list.forEach((n)-> System.out.println(n));
    }
        };


