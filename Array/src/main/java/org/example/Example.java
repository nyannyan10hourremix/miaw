package org.example;

public class Example {
    static void main() {
        int [] number = {1,43,2,7,0,5,4,14};
        int sum = 0;
        for(int i = 0; i < number.length; i++){
            sum+=number[i];
            } System.out.println("The sum of these numbers is: "+sum);
        for(int i = 0; i<number.length; i++){
            if (number[i]%2==0){
                System.out.println(number[i]);
            }
          }
        for(int num:number){
            sum+=num;
         }
        System.out.println(sum);
        }
    }

