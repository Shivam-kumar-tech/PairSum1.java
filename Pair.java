import java.util.*;
class Pair{
    public static boolean pairsum(int arr[],int target){
      //BRUTEFORCE METHOD:-  
    //     for(int i=0;i<arr.length;i++){
    //         for(int j=i+1;j<arr.length;j++){
    //         if(arr[i]+arr[j]==target){
    //             return true;  
    //     }
    //       }
    //     }
    //    return false; 
      
    // }
    // TWO POINTER APPROACH:-
    int lp=0;
    int rp=arr.length-1;
    while(lp<rp){
        int sum = arr[lp]+arr[rp];
        if(sum== target){
            return true;
        }
        else if(sum<target){
            lp++;
        }
         else {//arr[lp]+arr[rp]>target
            rp--;
        }
    }
    return false;
}
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        int target=5;
        System.out.println(pairsum(arr,target));
    }
}