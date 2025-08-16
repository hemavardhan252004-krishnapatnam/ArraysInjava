import java.util.*;
public class Smallest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("the array is: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        int temp=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]<temp){
                temp=arr[i];
            }
        }
        System.out.println("the smallest number is: ");
        System.out.println(temp);
        sc.close();
    }
    
}
