import java.util.Scanner;

public class P3_Train_Arrival_24_Hour {
    public static void main(String[] args) {
        System.out.println("Enter the departure time: ");
        Scanner sc = new Scanner(System.in);
        String departureTime = sc.nextLine();
        System.out.println("Enter the Travel Duration");
        int dur = sc.nextInt();
        String[] timeParts = departureTime.split(":");
        int hour = Integer.parseInt(timeParts[0]);
        int min = Integer.parseInt(timeParts[1]) + (hour * 60);

        int minDay = 24 * 60;
        int day = (min + dur) / minDay;
        min = (min + dur) % minDay;

        hour = min / 60;
        min = min % 60;

        System.out.println("Arrival Time: " + hour+":"+min+" (+" + day+" day)");
    }
}
