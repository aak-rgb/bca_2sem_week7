
package com.mycompany.week7;

public class palin_string {
    public static void main(String[] args) {
        String s="madam";
        String rev="";
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            rev = ch + rev;
        }
        if(s.equals(rev)){
            System.out.println("It is a palindrome string");
        }
        else{
            System.out.println("It is not a palindrome string");
        }
    }
    
}
