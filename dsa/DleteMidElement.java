/*write a progarm to delete an element at the midddle of the stack using Non recusion*/
import java.util.*;
class DeleteMidElement {
    public void doDelelte() {
        Stack st = new Stack();
        st.push(45);
        st.push(34);
        st.push(38);
        st.push(32);
        st.push(22);
        st.push(12);
        st.push(23);
        System.out.println(st);   
        int mid = st.size()/2;//For Search Mid Element
        System.out.println("Mid "+mid); 
        int [] ar = new int[mid];//To store top elemets in array
        int j=0;
        for(int i=1; i<=mid; i++) {
            int top = (int)st.peek();
            ar[j]=top;
            j++;
            st.pop();
        }
        st.pop();//Now We Successful Remove Our Mid Element
        for(int k=j-1; k>=0; k--) {//to push array element into stack
            st.push(ar[k]);
        }
        System.out.println("After Dleted...");
        System.out.println(st);
    }
}
public class DleteMidElement
{
	public static void main(String[] args) {
	   DeleteMidElement p = new DeleteMidElement();
	   p.doDelelte();
	}
}