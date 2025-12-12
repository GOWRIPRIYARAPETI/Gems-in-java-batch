package com.javaprogramming.Arrays;

import java.util.Arrays;

public class copyArray {
   public static void main(String[] args){
       int[]a={10,20,30,40,50};
       int[]b=new int[a.length];
       int lb=0,ub=a.length-1;
       for(int i=lb;i<=a.length-1;i++){
           b[i]=a[i];
       }
       System.out.println(Arrays.toString(b));
   }
}