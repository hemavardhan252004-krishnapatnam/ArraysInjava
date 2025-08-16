import java.util.*;
public class Primenum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int factors=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                factors++;
            }
        }
        if(factors==2){
            System.err.println(n+" Is prime");
        }else{
            System.out.println(n+" Is not a prime");
        }

    }
    
}
