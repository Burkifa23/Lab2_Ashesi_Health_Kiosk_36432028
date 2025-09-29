// Task 0
import java.util.Scanner;

public class HealthKiosk {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("|**Welcome to the Ashesi Health Kiosk!**|");

        // Task 1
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

        // Task 2
        double weight, height, bmi, rBMI, rqrDosage, degAngle, radAngle, sinAngle, cosAngle;
        String bmiCategory="";
        int numTablets;


        if (serviceRouter.equals("Triage Desk")){
            System.out.print("""
                    **Welcome To the Triage Desk!**
                    Health Metric:\s
                    1 for BMI\s
                    2 for Dosage round-up\s
                    3 for simple trig helper\s
                    Choose an option:""");
            int metricOption = input.nextInt();
            // Option 1: BMI quick calc
            if (metricOption==1){
                System.out.println("**Body MAss Index Quick Calculation**");
                System.out.print("Enter Weight (kg): ");
                weight = input.nextDouble();
                System.out.print("Enter height (m): ");
                height = input.nextDouble();
                bmi= weight/Math.pow(height,2);
                rBMI = Math.round(bmi*10) / 10.0;

                if(rBMI<18.5) {
                    bmiCategory = "Underweight";
                } else if (rBMI>=18.5 && rBMI<=24.9) {
                    bmiCategory="Normal";
                } else if (rBMI>=25.0 && rBMI<=29.9) {
                    bmiCategory="Overweight";
                } else if (rBMI>=30.0) {
                    bmiCategory ="Obese";
                }
                System.out.printf("BMI: %f Category: %s",rBMI,bmiCategory);
            }
            // Dosage Round-up
            else if (metricOption==2) {
                System.out.println("**Dosage Round-Up**");
                System.out.print("Enter Required Dosage(mg): ");
                rqrDosage = input.nextDouble();
                numTablets = (int) Math.ceil(rqrDosage/250);
                System.out.printf("Tablets: %d", numTablets);
            }

            // Simple Trig Helper
            else if (metricOption==3) {
                System.out.println("**Trigonometry Help**");
                System.out.print("Enter an angle(degrees): ");
                degAngle= input.nextDouble();
                radAngle= Math.toRadians(degAngle);
                sinAngle = Math.round(Math.sin(radAngle)*1000)/1000.0;
                cosAngle = Math.round(Math.cos(radAngle)*1000)/1000.0;
                System.out.printf("Angle: %f°=  %.3f radians",degAngle, radAngle);
                System.out.printf("\nSin(%.3f)= %.3f radians", radAngle, sinAngle);
                System.out.printf("\nCos(%.3f)= %.3f radians", radAngle, cosAngle);
            }


        }

        input.close();


    }
}
