// o(n3) and o(n2)
class ThreeSum {
  
    static boolean hasTripletSum(int[] arr, int target) {
        int n = arr.length;
        
       
        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (arr[i] + arr[j] + arr[k] == target)
                        return true; // If a triplet is found
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 4, 45, 6, 10, 8 };
        int target = 14;
        
        if (hasTripletSum(arr, target))
            System.out.println("Sum present");
        else
            System.out.println("Sum not present");
    }
}