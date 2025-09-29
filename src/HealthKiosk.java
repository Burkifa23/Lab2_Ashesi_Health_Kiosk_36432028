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

        double weight, height, bmi, rqrDosage, degAngle, radAngle, cosAngle;
        double sinAngle=0.0;
        double rBMI = 0.0;
        String bmiCategory="";

        int numTablets=0;
        int metricOption=0;



        // Task 2
        if (serviceRouter.equals("Triage Desk")){
            System.out.print("""
                    **Welcome To the Triage Desk!**
                    Health Metric:\s
                    1 for BMI\s
                    2 for Dosage round-up\s
                    3 for simple trig helper\s
                    Choose an option:""");
            metricOption = input.nextInt();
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
                System.out.printf("BMI: %.1f Category: %s\n",rBMI,bmiCategory);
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
            } else{
                System.out.println("Error, Metric Option can only be 1, 2, or 3.");
            }


        }

        // Task 3
        char randomChar = (char) ('A' + (int)(Math.random() * 26));

        String digits="";
        String ID;
        for (int i = 0; i < 4; i++) {
            // the range from 3 to 9 is 7
            int digit = 3 + (int)(Math.random() * 7);
            digits+=digit;
        }
        ID=randomChar+digits;
        System.out.println(ID);
        if (ID.length()!=5){
            System.out.println("Invalid: length");
        } else {
            if (!Character.isLetter(ID.charAt(0))){
                System.out.println("Invalid: first char must be a letter");
            } else{
                if (!(Character.isDigit(ID.charAt(1))&&Character.isDigit(ID.charAt(2))&&Character.isDigit(ID.charAt(3))&&Character.isDigit(ID.charAt(4)))){
                    System.out.println("Invalid: last 4 must be a digit");
                }
                else{
                    System.out.println("ID OK");
                }
            }
        }

        // Task 4
        System.out.print("Enter your first name: ");
        String firstName = input.next();
        char firstLetter = firstName.charAt(0);
        char base = Character.toUpperCase(firstLetter);
        System.out.println("Base code = "+ base);

        char shiftedBase = (char)('A' + (base - 'A' + 2) % 26);
        System.out.println("Shifted letter of base code = "+ shiftedBase);
        String lastTwo = ID.substring(ID.length()-2);
        System.out.println("Last two characters for ID (task 3): "+ lastTwo);



        System.out.printf("Student chose option %d in Task 2\n", metricOption);
        int metric = 0;
        if (metricOption==1)
            metric = (int) rBMI;
        else if (metricOption==2)
            metric=numTablets;
        else if (metricOption==3)
            metric= (int) Math.round(sinAngle*100);

        String displayCode = shiftedBase + lastTwo +"-"+metric;
        System.out.println("Display Code: "+displayCode);


        // Task 5
        switch(service){
            case 'P' -> System.out.println("PHARMACY | ID= " + ID + " | Code= "+ displayCode);
            case 'T' -> System.out.println("TRIAGE | ID= " + ID + " | Code= "+ displayCode);
            case 'L' -> System.out.println("LAB | ID= " + ID + " | Code= "+ displayCode);
            case 'C' -> System.out.println("COUNSELING | ID= " + ID + " | Code= "+ displayCode);
        }

        input.close();


    }
}
