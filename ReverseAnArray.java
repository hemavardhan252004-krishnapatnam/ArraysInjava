import java.util.*;
public class ReverseAnArray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n: ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the "+n+" elements to be inserted in an array");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("the array is: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }System.out.println();

        int temp[]=new int[n];
        for(int i=0;i<n;i++){
            temp[i]=arr[n-1-i];
        }
        System.out.println("the array after reversing is: ");
        for(int i=0;i<n;i++){
            System.out.print(temp[i]+" ");
        }
        sc.close();
    }

}