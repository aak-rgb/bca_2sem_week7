
package com.mycompany.week7;

public class anagram {
    public static void bubblesort( char[] arr ){
        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-i-1; j++){
                if(arr[j]>arr[j+1]){
                    char temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        String s1="listen";
        String s2="silent";
        
        if(s1.length()!=s2.length()){
            System.out.println("NOT ANAGRAMS");
            return;
        }
        
        char[] arr1= new char[s1.length()];
        char[] arr2= new char[s2.length()];
        
        for(int i=0; i<s1.length(); i++){
            arr1[i]=s1.charAt(i);
            arr2[i]=s2.charAt(i);
        }
        
        bubblesort(arr1);
        bubblesort(arr2);
        
        boolean isanagram=true;
        
        for(int i=0; i<arr1.length; i++){
            if(arr1[i]!=arr2[i]){
                isanagram=false;
                break;
            }
        }
        
        if(isanagram){
            System.out.println("ARE ANAGRAMS");
        }
        else{
            System.out.println("NOT ANAGRAMS");
        }
    }
    
}
