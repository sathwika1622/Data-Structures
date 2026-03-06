class Node{
int data;
Node next;
}
class LinkedList{
public static void main(String[] args){
createll();
}
static void createll(){
Node n1=new Node();
n1.data=100;
n1.next=null;
Node head= n1;
while(head!=null){
System.out.println(head.data+ "->");
head=head.next;
}
}
}