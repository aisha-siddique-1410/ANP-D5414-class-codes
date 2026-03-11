import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        
    //    for (int i=1; i<=10; i++){
    //      System.out.println("Hello World");
    //    }


    // while loop

    // int i=1;
    // while(i<=10){
    //      System.out.println("Hello World");
    //      i++;
    // }

    // Scanner sc = new Scanner(System.in);

    // int LuckyNum = 7;
    // int guessNum = 0;

    // while(guessNum != LuckyNum){
    //     System.out.println("Guess the lucky number");
    //     guessNum = sc.nextInt();


    //     if(guessNum == LuckyNum){
    //         System.out.println("You are the winner");
    //     }else {
    //        System.out.println("Try again"); 
    //     }
    // }

    // do-while loop

//     int i=11;

//     do {
//         System.out.println("Hello World");
//         i++;
//     }while (i<=10);

       

//     }
    
// }

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt(); // 255  // 25 // 2

        int counteven = 0;
        int countodd =0;

       while (num > 0){

        int digit = num % 10;
            if ( digit %2 == 0){
                counteven++;
            }else {
                countodd++;
            }
            num = num/10;

        }
        System.out.println("Total even numbers: " + counteven);
        System.out.println("Total odd numbers: " + countodd);
        sc.close();
     }
        
    }