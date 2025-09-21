
package com.mycompany.week7;

public class binary_search {
    public static void main(String[] args) {
        int a[]={1, 2, 3, 5};
        int key=3;
        int start =0;
        int end = a.length-1;
        int mid=(start+end)/2;
        int index=0;
        boolean ispresent= false;
        while(start<=end){
            mid=(start+end)/2;
            if(a[mid]==key){
                index= mid;
                ispresent=true;
                break;
            }
            else if(a[mid]>key){
                end=mid-1;
            }
            else if(a[mid]<key){
                start=mid+1;
            }
            mid=(start+end)/2;
        }
        if(ispresent){
            System.out.println("The element is present at "+ index);
        }
        else{
            System.out.println("The element is not present");
        }
    }
    
}
