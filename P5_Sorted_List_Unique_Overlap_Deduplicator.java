import java.util.ArrayList;

public class P5_Sorted_List_Unique_Overlap_Deduplicator {
    static void main() {
        ArrayList<Integer> result = new ArrayList<>();
        int[] a = {10, 20, 20, 30, 50};
        int[] b = {20, 20, 30, 30, 40};

        int indexA = 0;
        int indexB = 0;

        while(indexA < a.length && indexB < b.length) {
            int elementa = a[indexA];
            int elementb = b[indexB];

            if(elementa == elementb) {
                if(result.isEmpty() || result.getLast() != elementa)
                    result.add(elementa);
                indexA++;
                indexB++;
            }
            else if(elementa < elementb) {
                indexA++;
            }
            else {
                indexB++;
            }
        }
        System.out.println(result);
    }
}