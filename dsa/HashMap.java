import java.util.HashMap;
class MyHashMap {
    public void show() {
        HashMap h = new HashMap();//it  will store key value pair the searching technique is constant it will take same time to run 1 lakh number jo time 1 number lega same timme 
        h.put(100,0);
        h.put(123,1);
        h.put(169,2);
        h.put(169,2);
        System.out.println(h);
        if(h.containsKey(100)) {//to find key or containsValue
            System.out.println("Found");
        } else {
            System.out.println("Not Found");
        }
    }
}
public class HashMap
{
	public static void main(String[] args) {
		MyHashMap p = new MyHashMap();
		p.show();
	}
}
