import java.util.*;
public class NoPrimeNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the start value: ");
        int start=sc.nextInt();
        System.out.println("Enter the stop value: ");
        int end=sc.nextInt();
        int Primenum=0;
        for(int num=start;num<=end;num++){
            int factors=0;
            for(int i=1;i<=num;i++){
                if(num%i==0){
                    factors++;
                }
            }
            if(factors==2){
                Primenum++;
            }
        }
        System.out.println("the numbers between "+start+" and "+ end+" are "+Primenum);
    }
    
}
