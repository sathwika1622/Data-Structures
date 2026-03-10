import java.util.PriorityQueue;
class Node{
int val;
Node(int val){
this.val=val;
}
}
class MinHeapEx2{
public static void main(String[] args){
PriorityQueue<Node> minHeap =new PriorityQueue<>((a,b)->a.val-b.val);
minHeap.add(new Node(10));
minHeap.add(new Node(5));
System.out.println(minHeap.peek().val);
}
}