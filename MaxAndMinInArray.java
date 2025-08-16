import java.util.*;
public class MaxAndMinInArray{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<=n-1;i++){
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<=n-1;i++){
            if(arr[i]>arr[0]){
                max=arr[i];

            }if(arr[i]<arr[0]){
                min=arr[i];
            }
        }
        System.out.println("Maximum element in an array is:"+max);
        System.out.println("Minimum element in an array is:"+min);
    }
}