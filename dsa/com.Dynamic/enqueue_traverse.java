/*****  ______________________________________________________________________*****/
class Node {
    int no;
    Node next;//it can store address
}
class MyQueue {
    Node front = null;
    Node rear =null;
    public void enQueue(int no) {
        Node p = new Node();                   
        p.no = no;                          
        p.next = null;                  
        if(front == null && rear == null) { 
            front = p;
            rear = p;
        } else {
            rear.next = p;
            rear = p;
        }
    }
    public void traverse() {
            Node temp;
            temp = front;
              //temp=301
            while(temp != null) {
                System.out.print(temp.no+ "\t"); //10,20,30
                temp = temp.next; //201,301,null
            }
    }
// delete first node who is insert
    public void deQueue() {
        if(front == null && rear == null) {
            System.out.println("queue is empty");
        } else {
            System.out.println("Deleted item =" +front.no);
            if(front == rear) {
                front = null;
                rear = null;
            } else {
                front = front.next;
                
            }
        }
    }
    public String toString() {
        if(front == null && rear == null) {
            return "[ ]";
        }else {
            String data = "[";
            Node temp = front;
            while(temp!= null) {
                data = data + "\t"+ temp.no;
            }
            data = data + "\t" + "]";
            return data;
        }
        public void sumofAllElement() {
            if(front == null && rear == null) {
            System.out.println("queue is empty");
        } else {
            Node temp;
            temp =front;
            int sum=0;
            while(temp!=null) {
                sum= sum+temp.no;
                temp=temp.next;
            }
        }
        }
    }
}
public class enqueue_traverse
{
	public static void main(String[] args) {
		MyQueue p = new MyQueue();
		p.enQueue(10);
		p.enQueue(20);
		p.enQueue(30);
		p.enQueue(40);
		p.traverse();
		p.deQueue();
		System.out.println("");
		p.traverse();
		System.out.println("");
		System.out.println(p);
		p.sumofAllElement();
	}
}