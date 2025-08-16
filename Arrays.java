import java.util.*;
public class Arrays{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of N: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the Array values:");
        for(int i=0;i<=n-1;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("the array is");
        int sum=0;
        for(int i=0;i<=n-1;i++){
            System.out.print(arr[i]+" ");
            sum=sum+arr[i];
        }
        System.out.println();
        System.out.println("the sum of array is: ");
        System.out.println(sum);
    }
}