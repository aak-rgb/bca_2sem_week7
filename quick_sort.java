
package com.mycompany.week7;

public class quick_sort {
    public static int partition(int a[], int low, int high){
        int pivot=a[high];
        int i=low-1;
        for(int j=low; j<high; j++){
            if(a[j]<pivot){
                i++;
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
            }
        }
        i++;
        int temp=a[i];
        a[i]=pivot;
        a[high]=temp;
        return i;
    }
    public static void qsort(int a[], int low, int high){
        if(low<high){
            int pidx=partition(a, low, high);
            
            qsort(a, low, pidx-1);
            qsort(a, pidx+1, high);
        }
    }
    public static void main(String[] args) {
        int a[]={3, 4, 1, 2, 5};
        qsort(a, 0, a.length-1);
        for(int e:a){
            System.out.println(e);
        }
    }
    
}
