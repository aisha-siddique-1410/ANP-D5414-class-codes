import java.util.Scanner;

public class ArrayExample {

    public static void main(String[] args) {

        // sum of the marks
    //     int[] marks = {60, 75, 90, 80, 76};

    //     int sum = 0; // 60

    //    for(int i=0; i<marks.length; i++){  // i =1
    //     // System.out.println(marks[i]);
    //     sum = sum + marks[i];  // 60 + 75


    //    }
    //    System.out.println(sum);

       // to take input from user for an array and print it
       // Enter the number of elements in array
       // enter the values 
       // print it

       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the size of array");
       int size = sc.nextInt(); // 5

       int [] arr = new int[size];

       System.out.println("Enter the elements of array");
       for(int i=0; i<size; i++){
        arr[i] = sc.nextInt();
       }

       int largest = arr[0];
        for(int i = 0; i < size; i++) {
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.println("Largest element = "+largest);

       
  // create an array by taking input from user then print the largest number in the array

    }
    
}
