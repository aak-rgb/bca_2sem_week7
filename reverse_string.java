
package com.mycompany.week7;

public class reverse_string {
    public static void main(String[] args) {
        String s="abcd";
        String rev="";
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            rev = ch + rev;
        }
        System.out.println("The reversed string is "+rev);
    }
    
}
