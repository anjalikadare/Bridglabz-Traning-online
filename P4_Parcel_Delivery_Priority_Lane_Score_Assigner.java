public class P4_Parcel_Delivery_Priority_Lane_Score_Assigner {
    public static void main(String[] args) {
        String fragile = "Yes";
        String Perishable = "No";
        String Express = "Yes";
        int Distance = 250;

        Integer count = 0;
        if(fragile.equalsIgnoreCase("yes")) {
            count += 40;
        }if(Perishable.equalsIgnoreCase("yes")) {
            count += 50;
        }if(Express.equalsIgnoreCase("yes")) {
            count += 30;
        }if(Distance > 200) {
            count += 20;
        }
        String grade = switch(count) {
            case Integer m when(m  >= 80) -> "Tier-1 Urgent";
            case Integer m when(m  > 40 && m < 80) -> "Tier-2 Fast";
            default -> "Tier-3 Standard";
        };
        StringBuilder output = new StringBuilder();
        output.append("Priority Score: ");
        output.append(count);
        output.append(" | " + grade);
        System.out.println(output);
    }
}
