package org.example;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        int [] array = new int [4];
        array[0]=1;
        array[1]=4;
        array[2]=8;
        array[3]=8; //two ways, second is shorter
        int [] array2 = {221,45,1,8};
        String [] name = {"hahah","kvas","bruni"};
        for(int i = 0; i<name.length; i++){
            System.out.println(name[i]);
        }
    }
}
