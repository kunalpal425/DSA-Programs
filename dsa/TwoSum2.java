/* Optimize code of TwoSum*/


import java.util.*;
class TwoSumProblem {
    public void doSum() {
        int[] ar = {7,5,2,6,11,14};
        int target=9;
        HashMap m = new HashMap();
        for(int i=0; i<ar.length; i++) {
            int complement= target-ar[i];
            if(m.containsKey(complement)) {
                System.out.println("[" +ar[i] +"," + complement +"]");
            } else {
                m.put(ar[i],i);
            }
        }
    }
}

public class TwoSum2
{
	public static void main(String[] args) {
		TwoSumProblem p = new TwoSumProblem();
		p.doSum();
	}
}