import java.util.Scanner;

public class HealthKiosk {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("|**Welcome to the Ashesi Health Kiosk!**|");
        System.out.println("""
                • P → Pharmacy\s
                • L → Lab\s
                • T → Triage\s
                • C → Counseling\s
                """);
        System.out.print("Enter Service Code: ");
        char response = input.next().charAt(0);
        char service = Character.toUpperCase(response);
        String serviceRouter = "";
        switch(service){
            case 'P'-> serviceRouter = "Pharmacy Desk";
            case 'L'-> serviceRouter = "Lab Desk";
            case 'T'-> serviceRouter = "Triage Desk";
            case 'C'-> serviceRouter = "Counseling Desk";
            default -> System.out.println("Invalid service code");
        }
        System.out.println("Go to: "+ serviceRouter);

        input.close();


    }
}
