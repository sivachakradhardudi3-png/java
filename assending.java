import java.util.Scanner;
import java.util.Arrays;

    class Main { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        
        System.out.print("Enter number of Elements: ");
        
        int n = sc.nextInt();
        System.out.print("elements " +  n  + " Numbers: ");
        int[] arr = new int[n]; 
 
        for (int i = 0; i < n; i++) { 
            arr[i] = sc.nextInt(); 
        } 
 
        Arrays.sort(arr); 
 
        for (int i = 0; i < n; i++) { 
            System.out.print(arr[i]); 
            if (i < n - 1) { 
                System.out.print(" "); 
            } 
        } 
 
        sc.close(); 
    } 
} 