import java.util.Arrays;

public class Sorting {
    public static void main(String[] args) {
        int[] arr = {6, 3, 9, 5, 2, 8};
        int n= arr.length;
        int k = 3; 
        int result = quickSort(arr, 0, n-1, k-1);  
        System.out.println("kth smallest element: " + result);

        // for(int i=0; i<n; i++){
        //     System.out.print(arr[i] + " ");
        // }
        
    }

     public static int quickSort(int arr[] , int low , int high, int k){
        if(low < high){
            int pivotidx = partition(arr, low, high);

            if(pivotidx == k){
                return arr[pivotidx];
            } else if (pivotidx > k){
                return  quickSort(arr, low, pivotidx-1, k);  // smaller

            } else {
                return  quickSort(arr, pivotidx+1, high, k); // greater

            }

         
           
        }
           return -1;

    }


     public static int partition(int arr[], int low, int high){
        int pivot = arr[high]; // arr[5] = 8
        int idx = low -1;   // this is pointer to make space for smaller elements

        for(int j= low; j<high; j++){  // j= 6 3 9 5 2  // low = 0, high = 5
            if (arr[j] < pivot){
                idx++;
                // swap  : swappping of smaller elements
                int temp= arr[idx];
                arr[idx] = arr[j];
                arr[j] = temp;
            }

        }

        idx++;
        int temp = arr[idx];
        arr[idx] = pivot;
        arr[high] = temp;
        return idx;   // correct pivot index


    } 


    // Modify the code  to print the array after each partition



    // public static void conquer(int arr[], int si, int mid, int ei){
    //     int merged[] = new int[ei-si+1];

    //     int idx1 = si;
    //     int idx2 = mid+1;
    //     int x = 0;  // pointer for merged array

    //     while (idx1 <= mid && idx2 <= ei){
    //         if(arr[idx1]<= arr[idx2]){
    //             merged[x++] = arr[idx1++];
    //             // x++; idx1++;
    //         } else {
    //             merged[x++] = arr[idx2++];
    //         }
    //     }

    //     while (idx1 <=mid){
    //         merged[x++] = arr[idx1++];
    //     }

    //     while (idx2 <=ei){
    //         merged[x++] = arr[idx2++];
    //     }

    //     for(int i=0, j=si; i<merged.length; i++, j++){
    //         arr[j] = merged[i];
    //     }

    

    // }

    // public static void divide(int arr[], int si, int ei){

    //     if(si >= ei){
    //         return;
    //     }
    //     // int mid = (si+ei) /2;
    //     int mid  = si + (ei-si)/2;
    //     divide(arr, si, mid);
    //     divide(arr, mid+1, ei);
    //     conquer(arr, si, mid, ei);
    // }

    

        // Bubble sort

    //     int[] arr = {5, 3, 8, 4};
    //      for(int i=0; i<arr.length-1; i++){
    //         for( int j=0 ; j<arr.length-1-i; j++){
                
    //             if(arr[j] < arr [j+1]){

    //                 int temp= arr[j];
    //                 arr[j] = arr[j+1];
    //                 arr[j+1] = temp;
    //             }

    //         }
    //      }
    //      for ( int num : arr){
    //     System.out.println(num + " ");
    // }

    // Find the largest number using bubble sort logic


    // SELECTION SORT

    // int[] arr = {5, 3, 8, 4};

    // for( int i=0; i<arr.length-1; i++){
    //     int minIndex = i;

    //     for(int j = i+1; j<arr.length; j++ ){
    //         if(arr[j] < arr[minIndex]){
    //             minIndex = j;
    //         }
    //     }

    //     int temp = arr[i];
    //     arr[i] = arr[minIndex];
    //     arr[minIndex] = temp;
    // }
    //     // print the array after every pass
    // }


    //INSERTION SORT

    // int[] arr = {5,3,8,4};

    // for(int i=1; i< arr.length; i++){
    //     int key = arr[i];
    //     int sorted = i-1;

    //     while(sorted>=0 && arr[sorted] > key){
    //         arr[sorted+1] =arr[sorted];
    //         sorted--;

    //     }

    //     arr[sorted+1] = key;
    // }
    

    // merged sort
//     int arr[] = {6, 3, 9, 5, 2, 8};
//     int n = arr.length;

//     divide(arr, 0, n-1);
//     // print
//     for(int i=0; i<n; i++){
//         System.out.print(arr[i] +" ");
//     }

//     // merger two sorted array
//     import java.util.Arrays;

// public class MergeSort {
//     public static void main(String[] args) {
//         int[] arr1 = {2, 5, 8};
//         int[] arr2 = {1, 3, 7};
//         int[] mergedarr = new int[arr1.length + arr2.length];

//         int idx1 = 0;
//         int idx2 = 0;
//         int x = 0; 

       
//         while (idx1 < arr1.length && idx2 < arr2.length) {
           
//             if (arr1[idx1] <= arr2[idx2]) {
//                 mergedarr[x++] = arr1[idx1++];
//             } else {
//                 mergedarr[x++] = arr2[idx2++];
//             }
//         }

        
//         while (idx1 < arr1.length) {
//             mergedarr[x++] = arr1[idx1++];
//         }
        
//         while (idx2 < arr2.length) {
//             mergedarr[x++] = arr2[idx2++];
//         }

//         System.out.println(Arrays.toString(mergedarr));
//     }
// }

     
    
}
