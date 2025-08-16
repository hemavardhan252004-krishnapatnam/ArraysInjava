import java.util.*;
public class PasswordProblem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter UserName: ");
        String username=sc.nextLine();
        System.out.print("Enter Password: ");
        String n=sc.nextLine();
        int up=0,lc=0,sp=0,num=0,length=0;
        if(n.length()>=4){
            length++;
        }
        for(int i=0;i<n.length();i++){
            int c=n.charAt(i);
            if(c>='A'&&c<='Z'){
                up++;
            }else if(c>='a'&&c<='z'){
                lc++;
            }else if(c>='0'&&c<='9'){
                num++;
            }else{
                sp++;
            }
        }
        if(length>=1&&up>=1&&lc>=1&&sp>=1&&num>=1){
            System.out.println("Password set Successfully");
        }else{
            System.out.println("Password incorrect");
        }
    }
    
}
