import java.util.*;
public class SumOfArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<=n-1;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("the array is: ");
        for(int i=0;i<=n-1;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        int max=arr[0];
        int min=arr[0];
        System.out.print("Max element in an array is: ");
        for(int i=0;i<=n-1;i++){
            if(arr[i]>arr[0]){
                max=arr[i];
            }if(arr[i]<arr[0]){
                min=arr[i];
            }
        }
        System.out.println(max);
        System.out.println("The min element in an array is: "+min);
        int sum=0;
        System.out.print("sum of elements in an array is: ");
        for(int i=0;i<=n-1;i++){
            sum=sum+arr[i];
            
        }
        System.out.println(sum);

        int mul=1;
        for(int i=0;i<=n-1;i++){
            mul=mul*arr[i];
        }
        System.out.print("Products of elements in an array is: ");
        System.out.println(mul);
    }
    
}
