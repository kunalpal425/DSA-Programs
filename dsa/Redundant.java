//RedundantParenthesis
// ((a+b)) ---> Wrong or Redundant
// (a+(b+c)) ---> Right or Not Redundant

import java.util.*;
class RedundantParenthesis{
    public void doCheck(){
        String s = "(a+((b+c)))";
        Stack st = new Stack();
        int flag=0;
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(ch== '(' || ch== '+' || ch== '-' || ch== '*' || ch== '/'){
                st.push(ch);
            }else{
                if(ch == ')'){
                    flag =0;
                    while((char)st.peek()!= '('){
                        char top = (char)st.peek();
                        if(top == '+' || top == '-' || top == '*' || top == '/' ){
                            flag =1;
                        }
                        st.pop();//for delete operator
                    }//move while
                    st.pop();//pop the opening (
                }
            }
        } // end loop 
        System.out.print(st);
        if(flag ==0) {
            System.out.println("Redundant");
        }else{
            System.out.println("Not Redundant");
        }
    }
}
public class Redundant
{
	public static void main(String[] args) {
		RedundantParenthesis p = new RedundantParenthesis();
		p.doCheck();
	}
}