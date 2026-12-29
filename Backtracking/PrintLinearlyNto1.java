
public class PrintLinearlyNto1 {    // simply i want to print 3 2 1 

    private static void printLinearly(int i , int n){
        if(n<=0 || i>n){
            return;
        }
        printLinearly(i+1,n);
        System.out.print(i+" ");
    }
    public static void main(String[] args) {
        int i =1;
        int n = 4;
        printLinearly(i,n);
        
    }
}
