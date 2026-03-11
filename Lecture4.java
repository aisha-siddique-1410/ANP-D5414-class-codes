public class Lecture4 {

    // Recursive Function
    static void printNum(int n){
        if( n== 0)
            return;


        printNum(n-1);
        System.out.println(n);
        System.out.println("After recursion");
    }

    public static void main(String[] args) {
        printNum(5);
        System.out.println("main Function");
        
    }

   
    
}
