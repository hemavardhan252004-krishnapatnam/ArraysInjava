import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class ListImplementation{
    Node arr[];
    int n;
    ListImplementation(int n){
        this.arr=new Node[n];
        this.n=n;
    }
    void intialize(){
        for(int i=0;i<=n-1;i++){
            arr[i]=null;
        }
    }
    void addEdges(int v1,int v2){
        Node newNode=new Node(v2);
        if(arr[v1]==null){
            arr[v1]=newNode;
        }else{
            Node temp=arr[v1];
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newNode;
        }
    }
    void display(){
        for(int i=0;i<=n-1;i++){
            Node temp=arr[i];
            System.out.print(i+":");
            while(temp!=null){
                System.out.print(temp.data+"->");
                temp=temp.next;

            }System.out.print("null");
            System.out.println();
        }
    }
}
public class GraphUsingListAndArrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        GraphUsingListAndArrays obj=new GraphUsingListAndArrays();
        int n;
        System.out.println("Enter the number of vertices");
        n=sc.nextInt();
        ListImplementation lp=new ListImplementation(n);
        lp.intialize();
        lp.addEdges(0, 1);
        lp.addEdges(1, 3);
        lp.addEdges(2, 4);
        lp.addEdges(3, 2);
        lp.addEdges(4, 0);
        lp.addEdges(3, 3);
        lp.display();

    }
}
