
package com.mycompany.week7;
public class fibonacci {
    public static void fibRecurse(int first, int second, int n){
        if(n==0){
            return;
        }
        System.out.println(first+second);
        fibRecurse(second, first+second, n-1);
    }
    public static void fibSimple(int first, int second, int n){
        for(int i=1; i<=n; i++){
            int third= first + second; 
            System.out.println(third);
            first=second;
            second=third;
        }
    }
    public static void main(String[] args) {
        int n=7;
        int first=0;
        int second=1;
        
        System.out.println("using recursion:");
        System.out.println(first);
        System.out.println(second);
        fibRecurse(first, second, n-2);
        
        System.out.println("without using recursion: ");
        System.out.println(first);
        System.out.println(second);
        fibSimple(first, second, n-2);
    }
    
}
