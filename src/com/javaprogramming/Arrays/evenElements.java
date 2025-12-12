package com.javaprogramming.Arrays;

public class evenElements {
    public static void main(String[] args){
        int[]a={10,25,30,40,50,60};
        int lb=0,ub=a.length-1;
        for(int i=lb;i<=ub;i++){
            if(a[i]%2==0){
                System.out.println(a[i]);
            }
        }
    }
}
