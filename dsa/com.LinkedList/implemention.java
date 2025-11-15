
//implemention of link linkedlist 
class Node {
    int no;
    Node next;
}
class MyList {
    Node start = null;
    public void create(int number) {
        Node p = new Node();
        p.no = number;
        p.next = null;
        if(start == null) { //for the first node
            start=p;
        } else {
            Node temp;
            temp = start;
            while(temp.next !=null) {
                temp = temp.next;
            }
            temp.next=p;
        }
    }
    public void traverse() {
        if(start == null) {
            System.out.println("linkedlist is empty");
        } else {
            Node temp;
            temp = start;
            while(temp !=null) {
                System.out.print(temp.no + "\t");
                temp=temp.next;
            }
        }
    }
}


public class implemention
{
	public static void main(String[] args) {
		MyList p = new MyList();
		p.create(10);
		p.create(20);
		p.create(30);
		p.create(40);
		p.traverse();
	}
}