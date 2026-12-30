import java.util.Scanner;

public class P1_Water_Supply_Meter_Tiered_Commercial_Bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int usageWater = sc.nextInt();
        double bill = 0;
        int usage = usageWater;

        bill += 15 * Math.min(usage, 20);
        usage -= Math.min(usage, 20);

        if(usage > 0) {
                bill += 28 * Math.min(usage, 30);
                usage -= Math.min(usage, 30);
        }
        bill += (42 * usage) ;
        double levy = (0.12 * bill);

        if(usageWater < 15) {
            bill -= 100;
        }

        System.out.println("Usage Charge: Rs " + bill + " | Levy (12%): Rs "+levy +" | Total: Rs " + (bill + levy));
    }
}
