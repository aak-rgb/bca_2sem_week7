
package com.mycompany.week7;
public class fac_recurse {
    public static int calcFac(int n){
        if(n==1){
            return 1;
        }
        int facnm1=calcFac(n-1);
        int fac= n*facnm1;
        return fac;
    }
    
    public static void main(String[] args) {
        int n=4;
        int fac= calcFac(n);
        System.out.println("The factorial of the number "+ n + " is "+fac);
    }
}
