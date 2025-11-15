/***** Dynamic Implementation Of Stack ******/
class MyStack {
    int no;
    MyStack prev;
}

class DynamicImplementOfStack {
    MyStack top = null;

    public void push(int no) {
        MyStack p new MyStack();
        p.no =no;
        p.prev = null;
        if(top==null) {  //one element
            top = p; //p hold address and share it to top
        } else {  // two element
            p.prev = top;
            top = p;
        }
    }
}

public class Dynamic {
    public static void main(String[] args) {
        MyStack temp; // varible or refernece varible
       
        if (top == null) {
            System.out.println("stack is empty");
        } else {
            temp = top;
            while (temp != null) {
                System.out.print(temo.no);
                temp = temp.prev;
            }
        }
    }
}