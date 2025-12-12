package com.javaprogramming.Arrays;

public class evenIndex {
    public static void main(String[] args){
        int[]a={10,20,30,40,50};
        int lb=0,ub=a.length-1;
        for(int i=lb;i<=ub;i++){
            if(i%2==0){
                System.out.println(a[i]);
            }
        }
    }
}
