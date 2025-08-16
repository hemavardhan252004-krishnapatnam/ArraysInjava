class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class StackImplementationUsingLinkedlist {
    Node head;
    void insertAtEnd(int data){
        
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            return;
        }else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;

            }
            temp.next=newNode;
        }
    }
    void display(){
        Node temp=head;
        if(head==null){
            System.out.println("list is empty");
        }else{
            while (temp!=null) {
                System.out.print(temp.data+" ");
                temp=temp.next;

                
            }
        }
    }
    void pop(){
        if(head==null){
            System.out.println("underflow");
        }
        if(head.next==null){
            head=null;

        }else{
            Node temp=head;
            Node prev=temp;
            while(temp.next!=null){
                prev=temp;
                temp=temp.next;

            }
            prev.next=null;

        }
    }
    void push(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            return;
        }else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;

            }
            temp.next=newNode;
        }

    }
    public static void main(String[] args) {
        StackImplementationUsingLinkedlist obj=new StackImplementationUsingLinkedlist();
        obj.insertAtEnd(45);
        obj.insertAtEnd(46);
        obj.insertAtEnd(47);
        obj.insertAtEnd(48);
        obj.display();
        System.out.println();
        System.out.println("after poping of element List is:");
        obj.pop();
        obj.display();
        System.out.println();
        System.out.println("After performing pop operation the list is:");
        obj.push(23);
        obj.display();

    }
}
