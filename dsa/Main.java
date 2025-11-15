//check the validation of paranthesis
import java.util.*;
class ValidExpression{
   public void doCheck(){
       String s="[{()}]";
       Stack st=new Stack();
       int flag=0;
       for(int i = 0; i<s.length(); i++){
           char ch = s.charAt(i);
           if(ch=='[' || ch =='{' || ch=='('){
               st.push(ch);
           }else{
               char top=(char)st.peek();
               if(ch == ')'){
                   if(top!='('){
                       flag=1;//Something wrong
                       break;
                   }
               }
               if(ch=='}'){
                   if(top!='{'){
                       flag=1;//Something wrong
                       break;
                   }
               }
               if(ch==']'){
                   if(top!='['){//ye nhi hona chaye
                       flag=1;//Something wrong
                       break;
                   }
               }
               st.pop();
           }//End of else
       }//End of for loop
       if(flag==0 && st.isEmpty()) {
           System.out.println("Valid Expression");
       }else{
            System.out.println("Invalid Expression");
       }
   }   
}
public class Main
{
	public static void main(String[] args) {
	  ValidExpression p= new ValidExpression();
	  p.doCheck();
	}
}