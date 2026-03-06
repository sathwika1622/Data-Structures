class Node{
int data;
Node next;
Node(int data,Node next){
this.data=data;
this.next=next;
}
}
class LinkedList3{
public static void main(String[] args){
LinkedList3 l1=new LinkedList3();
Node head;
head=l1.createll();
l1.display(head);
System.out.println("\n");
l1.insert(head);
l1.display(head);

}
static Node createll(){
Node n1=new Node(300,null);
return n1;
}

static void insert(Node head){
Node temp=new Node(600,null);
Node current=head;
while(current.next!=null){
current=current.next;
}
current.next=temp;
}

void display(Node head){
while(head!=null){
System.out.print(head.data+ "->");
head=head.next;
}
}
}