package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class Main2 {
    public static void main(String[] args) {
//        Predicate<Integer> isPerfectSquare=n->{
//            int sqrt=(int) Math.sqrt(n);
//            return sqrt *sqrt==n;
//        };
//        int a=36;
//        boolean b=isPerfectSquare.test(a);
//        System.out.println(b);
//
//        int x=27;
//        boolean y=isPerfectSquare.test(x);
//        System.out.println(y);


 //            ------------------Task2---------------------------------
//        Integer[] nums = {
//                1,
//                7,
//                18,
//                25,
//                77,
//                300,
//                101
//        };
//
//       System.out.println("Original array: "+ Arrays.toString(nums));
//       Integer secondLargest= Arrays.stream(nums).distinct().sorted(Comparator.reverseOrder())
//                .skip(1).findFirst().orElse(null);
//
//        System.out.println(secondLargest);
//
//        Integer secondSmallest=Arrays.stream(nums).distinct().sorted(Comparator.naturalOrder())
//                .skip(1).findFirst().orElse(null);
//        System.out.println(secondSmallest);
//
//
//            ----------------------Task3---------------------------------

//        List< Student > student_list = new ArrayList< >();
//        student_list.add(new Student("Adriana Jamie", 15, "X"));
//        student_list.add(new Student("Felix Uisdean", 15, "X"));
//        student_list.add(new Student("Conceicao Palmira", 14, "X"));
//        student_list.add(new Student("Jair Camila", 14, "X"));
//        student_list.add(new Student("Micaela Rosana", 15, "X"));
//
//        for(Student s: student_list){
//            System.out.println(s.getName() +" "+s.getAge()+ " "+ s.getSClass());
//        }
//
//        System.out.println("-----------------");
//        student_list.sort(Comparator.comparing(Student:: getName));
//
//        for(Student s: student_list){
//            System.out.println(s.getName() +" "+s.getAge()+ " "+ s.getSClass());
//        }
//
//            -------------------------Task4---------------------------------



//        int start_prime=100;
//        int end_prime=200;
//
//       int sumOfPrimes= IntStream.rangeClosed(start_prime,end_prime).filter(Main2::isPrime).sum();
//        System.out.println(sumOfPrimes);
//
//        IntStream.rangeClosed(start_prime,end_prime).filter(Main2::isPrime).forEach(System.out::println);





    }











//    public  static  boolean isPrime(int n){
//        if(n<=1){
//            return false;
//        }
//        for (int i=2;i<=Math.sqrt(n);i++){//
//            if(n%i ==0){
//                return false;
//            }
//        }return true;
//    }
}
