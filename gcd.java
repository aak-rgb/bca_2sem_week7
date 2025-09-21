
package com.mycompany.week7;
public class gcd {
    public static int gcdRecurse(int n1, int n2){
        if(n2==0){
            return n1;
        }
        return gcdRecurse(n2, n1%n2 );
    }
    public static void gcdSimple(int n1, int n2){
        int min;
        if(n1>n2){
            min=n2;
        }
        else {
            min=n1;
        }
        for(int i=min; i>=1; i--){
            if(n1%i==0 && n2%i==0){
                System.out.println(i);
                break;
            }
        }
    } 
    public static void main(String[] args) {
        int n1=12;
        int n2=9;
        System.out.print("GCD with recursion: ");
        System.out.println(gcdRecurse(n1, n2));
        System.out.print("GCD without recursion: ");
        gcdSimple(n1, n2);
    }
}
