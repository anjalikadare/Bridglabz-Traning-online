public class P7_Array_sum_using_Recursion {
    public static void main(String[] args) {
        int[] arr = {10, 20 , 30, 40, 50};
        System.out.println(rec(0, arr));
    }
    public static int rec(int index, int[] arr) {
        if(index == arr.length) {
            return 0;
        }
        return arr[index] + rec(index + 1, arr);
    }
}
