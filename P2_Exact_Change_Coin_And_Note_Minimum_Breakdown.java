import java.util.Scanner;

public class P2_Exact_Change_Coin_And_Note_Minimum_Breakdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int paid = sc.nextInt();
        int ticket = sc.nextInt();
        int ret = paid - ticket;

        int[] denominations = {500, 200, 100, 50, 10, 2, 1};
        StringBuilder str = new StringBuilder();
        for(int note : denominations) {
            if((ret / note) > 0) {
                int count = ret / note;
                str.append(note + "x" + count+"\n");
                ret %= note;
            }
        }
        System.out.println(str);

    }
}
