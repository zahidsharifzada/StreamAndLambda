package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
//        String s="";
//        String s2="Zahid";
//
//        Predicate<String> isEmptyString= str ->str.isEmpty();
//
//        System.out.println(isEmptyString.test(s));
//        System.out.println(isEmptyString.test(s2));
        //  --------------------------------------------------
//                              TASK 2

//        List<String> stringlist= Arrays.asList("Red","Blue","Green","Yellow","White");
//        System.out.println("Original string: ");
//        for(String str: stringlist){
//            System.out.println(str);
//        }
//
//        stringlist.replaceAll(str ->str.toLowerCase());
//        System.out.println("Lower case string: ");
//        for(String str: stringlist){
//            System.out.println(str);
//        }
//        stringlist.replaceAll(str ->str.toUpperCase());
//        System.out.println("Upper case string: ");
//        for(String str: stringlist){
//            System.out.println(str);
//        }


//                          Task 3  -----------------------------------
//        List <Integer> list=Arrays.asList(1,4,2,7,6);
//        System.out.println("Original arrays: ");
//        for(Integer i: list){
//            System.out.println(i);
//        }
//
//       List<Integer> evenNumbers= list.stream().filter(n ->n%2==0).collect(Collectors.toList());
//        System.out.println("Even numbers: ");
//        for(Integer i: evenNumbers){
//            System.out.println(i);
//        }
//        List<Integer> oddNumbers= list.stream().filter(n ->n%2==1).collect(Collectors.toList());
//        System.out.println("Odd numbers: ");
//        for(Integer i: oddNumbers){
//            System.out.println(i);
//        }

//           -----------------------Task 4--------------------------
//        List<String> colors= Arrays.asList("Red","Blue","Green","Yellow","White");
//        System.out.println("Original strings: ");
//        for(String s: colors){
//            System.out.println(s);
//        }
//        colors.sort((str1,str2) ->str1.compareToIgnoreCase(str2));
//        System.out.println("Sorted strings: ");
//        for(String s: colors){
//            System.out.println(s);
//        }
//               ---------------------Task5----------------------------
//        List <Double> numbers=Arrays.asList(2.5,4.2,3.0,9.8);
//        System.out.println("Original list: ");
//        for(Double d: numbers){
//            System.out.println(d);
//        }
//        System.out.println("Average number: ");
//        double average=numbers.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
//        System.out.println(average);

        //         --------------------Task6------------------------

        //     List <Integer> numbers=Arrays.asList(1,1,14,3,3,2,21,4,5,2,13);

//        System.out.println("List elements: "+numbers);
//        List <Integer> unique_nums=new ArrayList<>();
//        numbers.stream().distinct().forEach(unique_nums::add);
//        System.out.println(unique_nums);

//           ----------------Task7---------------------

//        Predicate <Integer> isPrime= n-> {
//            if(n<1){
//                return false;
//            }
//            for (int i=2;i<=Math.sqrt(n);i++){
//                  if(n%i==0){
//                      return false;
//                  }
//            }
//            return true;
//        };
//
//        int n=17;
//       boolean b= isPrime.test(n);
//        System.out.println("17 ededi sade ededdirmi? "+b);
//
//        int n2=16;
//        boolean b2=isPrime.test(n2);
//        System.out.println(b2 ? "sade ededdir" : "murekkeb ededir");
//
//        boolean b3=isPrime.test(25);
//        System.out.println("25 ededi sade ededdirmi? "+ b3);

//           -----------------Task8-------------------------------
//        List <Integer> nums=Arrays.asList(2,4,5,6,3,7);
//        System.out.println("Original list: "+ nums);
//
//        Optional<Integer> max=nums.stream().max((x, y) ->x.compareTo(y));
//        Optional<Integer> min=nums.stream().min((x, y) ->x.compareTo(y));
//
//        System.out.println("Maximum value: "+max.orElse(null));
//        System.out.println("Minimum value: "+min.orElse(null));

//               -------------------------Task9-------------------

//                 List <Integer> numbers=Arrays.asList(12,3,1,3,5,4);
//        System.out.println("original list: "+ numbers);
//
//        int result=numbers.stream().reduce(1,(x,y) -> x*y).intValue();
//        System.out.println(result);
//
//        int result2=numbers.stream().reduce(0,(x,y) ->x+y).intValue();
//        System.out.println(result2);

//                 --------------------Task10---------------------
//        Predicate <String> isPalindrome= str-> {
//            String reversed=new StringBuilder(str).reverse().toString();
//            return str.equals(reversed);
//            };
//        String word="Zahid";
//        boolean b=isPalindrome.test(word);
//        System.out.println(b);
//
//        String word2="madam";
//        boolean b2=isPalindrome.test(word2);
//        System.out.println(b2);

//            -------------------Task11-----------------

//        List <Integer> numbers=Arrays.asList(12,3,1,3,5,4);
//        System.out.println("original list: "+ numbers);
//
//      int sum_squares_odd=numbers.stream().filter(n-> n%2 !=0).mapToInt(n-> n*n).sum();
//        System.out.println(sum_squares_odd);
//
//        int odd_squares_odd=numbers.stream().filter(n-> n%2 ==0).mapToInt(n-> n*n).sum();
//        System.out.println(odd_squares_odd);

//           -----------------Task12---------------------------

//        List < String > colors = Arrays.asList("Red", "Green", "Blue", "Orange", "Black");
//        System.out.println("Colors in the list: "+ colors);
//
//        String color="Blue";
//        Predicate<String> searchcolor= word ->word.equals(color);
//        boolean b=colors.stream().anyMatch(searchcolor);
//        System.out.println(b);

//           -----------------Task13---------------------------
//        List < String > colors = Arrays.asList("Red", "Green", "Blue", "Orange", "Black");
//        System.out.println("Colors in the list: "+ colors);
//
//        int max=colors.stream().mapToInt(String::length).max().orElse(0);
//        System.out.println(max);
//
//        int min=colors.stream().mapToInt(String::length).min().orElse(0);
//        System.out.println(min);

    }
       }


