import java.util.*;
class SearchElement {
    public void charString(){
        String s="kunal";
        Stack sc =  new Stack();
        for(int i=0; i<s.length(); i++) {
            sc.push(s.charAt(i));
        }
        System.out.println(sc);
        }
}
public class Greatestchar
{
	public static void main(String[] args) {
		SearchElement p = new SearchElement();
		p.charString();
	}
}