class Node{
int data;
Node next;
Node(int data,Node next){
this.data=data;
this.next=next;
}
}
class LinkedList1{
public static void main(String[] args){
createll();
}
static void createll(){
Node n1=new Node(200,null);
Node head= n1;
while(head!=null){
System.out.println(head.data+ "->");
head=head.next;
}
}
}