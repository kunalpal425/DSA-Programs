/** Two sum problem 
Type of solving-
1.Bryte NumberFormatException
2.Better Approach or no pointer
3. Optimization
Explain-Sum of two array element that are equal to target
**/

/** Better Approach or no pointer*/
import java.util.*;
class TwoSumProblem {
    public void doSum() {
        int [] ar = {7,5,2,6,11,14};
        for(int i=0; i<ar.length; i++) {
            System.out.print(ar[i]+ "\t");
        }
        Arrays.sort(ar);//to sort element //it will take aprox o(nlogn)
        System.out.println("");
        for(int i=0; i<ar.length; i++) {
            System.out.print(ar[i]+ "\t");
        }
        int start=0;
        int end=ar.length-1;
        int target = 9;
        while(start<end) {
            if(ar[start]+ ar[end] == target) {
                System.out.println("[" + ar[start] + ","+ ar[end]+"]");
                end--;
            } else if(ar[start]+ ar[end]> target) {
                end--;
            } else {
                start++;
            }
        }
    }
}



public class TwoSumArray
{
	public static void main(String[] args) {
		TwoSumProblem p = new TwoSumProblem();
		p.doSum();
	}
}