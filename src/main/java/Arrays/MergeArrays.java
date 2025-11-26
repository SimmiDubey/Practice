package Arrays;

import java.util.Arrays;

public class MergeArrays {
    public static void main(String arg[]){

        int arr[] = {1,2,3,4,5};
        int arr1[] = {6,7,8,9,10};

        int[] merged = mergeArray(arr,arr1);
        System.out.println("Merged Array" + Arrays.toString(merged));
    }

    public static int[] mergeArray(int[]arr,int[]arr1){
        int n1 = arr.length;
        int n2=arr1.length;
        int[] merged = new int[n1+n2];
        int i=0,j=0,k=0;
        while(i < n1 && j < n2){
            if(arr[i]<=arr1[j]){
                merged[k++]= arr1[j++];
            }else {
                merged[k++]=arr1[j++];
            }
        }

        while(i<n1){
            merged[k++]=arr[i++];
        }
        while(j<n2){
            merged[k++]=arr1[j++];
        }
        return merged;
    }
}
