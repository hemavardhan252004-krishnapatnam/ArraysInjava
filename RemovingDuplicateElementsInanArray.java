import java.util.*;
public class RemovingDuplicateElementsInanArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("The array is:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        int temp[]=new int[n];
        int j=0;
        for(int i=0;i<n;i++){
            boolean isfound=false;
            for(int k=0;k<j;k++){
                if(arr[i]==temp[k]){
                    isfound=true;
                    break;
                }
            }
            if(!isfound){
                temp[j++]=arr[i];
            }
        }
        System.out.println("the array after removing duplicates is: ");
        for(int i=0;i<j;i++){
            System.out.println(temp[i]+" ");
        }
        sc.close();
    }
    
}
