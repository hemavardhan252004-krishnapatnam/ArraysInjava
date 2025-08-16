import java.util.*;
public class findingTwoArraysEqual {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr1[]=new int[n];
        for(int i=0;i<=n-1;i++){
            arr1[i]=sc.nextInt();
        }
        System.out.print("Array 1 is: ");
        for(int i=0;i<=n-1;i++){
            System.out.print(arr1[i]+" ");
        }
        System.out.println();
        int m=sc.nextInt();
        int arr2[]=new int[m];
        for(int j=0;j<=m-1;j++){
            arr2[j]=sc.nextInt();
        }
        System.out.print("Array 2 is: ");
        for(int j=0;j<=n-1;j++){
            System.out.print(arr2[j]+" ");
        }
        System.out.println();
        boolean isboolean=true;
        if(n!=m){
            isboolean=false;
        }else{
            for(int i=0;i<=n-1;n++){
                if(arr1[i]==arr2[i]){
                    isboolean=true;
                    break;
                }
            }
        }
        if(isboolean==true){
            System.out.println("Both arrays are equal");
        }else{
            System.out.println("both are not equal");
        }
    }
}
