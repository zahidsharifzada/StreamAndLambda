package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MainLambda {
    public static void main(String[] args) {

        SumCalculator sumCalculator= (x , y) ->x+y;
       int sum= sumCalculator.sum(7,5);

        System.out.println(sum);
        System.out.println(sumCalculator.sum(15,-25));

        }
    }
