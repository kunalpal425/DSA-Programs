/***  write a program implement a queue ***/
import java.util.*;
class QueueUsingStack{
    Stack st1 = new Stack();
    Stack st2 = new Stack();
    public void enQueue(int no) {
        st1.push(no);
    }
    public void deQueue() {
        if(st1.isEmpty() && st2.isEmpty()) {//both condition check
            System.out.print("Queue is Empty.....");
        }else {
            if(st2.isEmpty() && !st1.isEmpty()) {
               while(!st1.isEmpty()) {// jab tak st1 empty nhi jo jata
                  int top = (int)st1.peek();
                  st2.push(top);
                  st1.pop();
               }//after this loop all the element of st1 will be in st2 and st1 is empty
               int deleteItem = (int)st2.pop();
               System.out.println("Element Deleted From Queue is.."+deleteItem);
            } else {
                 int deleteItem = (int)st2.pop();
               System.out.println("Element Deleted From Queue is.."+deleteItem);
            }
        }
    }//End of deQueue
    public void traverse() {
        if(st1.isEmpty() && st2.isEmpty()) {
             System.out.println("Queue is Empty.....");
        } else {
            if(!st1.isEmpty() && st2.isEmpty()) {//case 1 if user only push the element and then check
                for(int i=0; i<st1.size(); i++){
                    int element =(int)st1.get(i);//index par rakhi value
                    System.out.print(element +"\t");
                }
            }else {
                for(int i=st2.size()-1; i>=0; i--) {//case 2 if user delete one element and then check the queue
                    int element=(int)st2.get(i);
                    System.out.print(element +"\t");
                }
                for(int i=0; i<st1.size(); i++){
                    int element =(int)st1.get(i);//index par rakhi value
                    System.out.print(element +"\t");
                }
            }
        }
    }//end of traverse
}
public class Implemention
{
	public static void main(String[] args) {
	    QueueUsingStack p = new QueueUsingStack();
	    p.traverse();
        p.deQueue();
	    p.enQueue(23);
	    p.enQueue(35);
	    p.enQueue(28);
	    p.enQueue(20);
	    p.enQueue(26);
	    p.traverse();    //case 1
	    p.deQueue();
	    System.out.println("");
	    p.traverse();    //case 2
	    p.enQueue(29);
	    p.enQueue(99);
	    System.out.println("");
	    p.traverse();   // case 3
	}
}
