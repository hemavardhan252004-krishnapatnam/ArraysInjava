import java.util.*;
public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<=n-1;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Array is: ");
        for(int i=0;i<=n-1;i++){
            System.out.print(arr[i]+" ");
        }System.out.println();
        int reversed[]=new int[n];
        for(int i=0;i<=n-1;i++){
            reversed[i]=arr[n-1-i];
            
        }
        System.out.println("Reversed Array is:");
        for(int i=0;i<=n-1;i++){
            System.out.print(reversed[i]+" ");
        }

        sc.close();
    }
    
}
