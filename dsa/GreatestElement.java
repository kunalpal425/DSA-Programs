
//write a program to find the gratest element on the stack

import java.util.*;
class GreatestElemntStack{
    public void doFind(){
        Stack st = new Stack();
        st.push(12);
        st.push(35);
        st.push(19);
        st.push(34);
        st.push(5);
        System.out.println(st);
        int max=(int)st.get(0);//12
        for(int i=1; i<st.size(); i++) {
            int element=(int)st.get(i);
            if(element > max) {
                max = element;
            }
        }
        System.out.print("Max "+max);
    }
}

public class GreatestElement
{
	public static void main(String[] args) {
		GreatestElemntStack p= new GreatestElemntStack();
		p.doFind();
	}
}