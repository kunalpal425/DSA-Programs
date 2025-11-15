/* Insert at bottom of the stack
*/

import java.util.*;
class InsertAt {
    public void doInsertAtBottom() {
        Stack st = new Stack();
        st.push(67);
        st.push(34);
        st.push(23);
        st.push(27);
        st.push(32);
        System.out.println(st);
        int [] ar = new int[st.size()];
        int j=0;
        while(!st.isEmpty()) {
            int top = (int)st.peek();
            ar[j] = top;
            j++;
            st.pop();
        }
        System.out.println(st);
        st.push(100);
        for(int k=j-1; k>=0; k--) {
            st.push(ar[k]);
        }
        System.out.println(st);
    }
}
public class InsertAtBottom
{
	public static void main(String[] args) {
		InsertAt p = new InsertAt();
		p.doInsertAtBottom();
	}
}