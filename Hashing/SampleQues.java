
import java.util.*;

public class SampleQues{

    // private static void HashQues(int[] arr , int q , int n){

    //     // q is the number of queries 

    //     // temporary array to store the frequency of each element
    //     int[] freq = new int[51]; // Assuming the elements are in the range 0 to 50

    //     // Count the frequency of each element in the input array
    //     for ( int i =0 ; i < n ; i++){
    //         freq[arr[i]] = freq[arr[i]] + 1;
    //     }

    //     // Process each query
    //     for ( int i = 0 ; i < q ; i++){
    //         Scanner sc = new Scanner(System.in);
    //         System.out.print("Enter the query element: ");
    //         int query = sc.nextInt();
    //         System.out.println("Frequency of " + query + " is: " + freq[query]);
    //     }
        
    // }

    private static void HashQues(int[] arr , int q , int n){

        // q is the length of the query

        // initialize a hashmap to store the frequency of each element
        HashMap<Integer , Integer> freqMap = new HashMap<>();

        // Count the frequency of each element in the input array
        for ( int i =0;i<n;i++){
            freqMap.put(arr[i], freqMap.getOrDefault(arr[i], 0) + 1);
        }

        Scanner sc = new Scanner(System.in);
        // Process each query
        for ( int i = 0 ; i < q ; i++){
            System.out.println("Enter the query element: ");
            int query = sc.nextInt();
            System.out.println("Frequency of " + query + " is: " + freqMap.getOrDefault(query, 0));
        }
    }
    public static void main(String[] args) {
        int[] arr = {2,3,2,5,3,2};
        int q = 4; // 2 3 5 7
        int n = arr.length;

        HashQues(arr , q , n);

    }
}